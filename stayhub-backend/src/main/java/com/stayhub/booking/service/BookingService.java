package com.stayhub.booking.service;

import com.stayhub.booking.dto.BookingResponseDto;
import com.stayhub.booking.dto.CreateBookingRequestDto;
import com.stayhub.booking.entity.Booking;
import com.stayhub.booking.enums.BookingStatus;
import com.stayhub.booking.mapper.BookingMapper;
import com.stayhub.booking.repository.BookingRepository;
import com.stayhub.exception.BadRequestException;
import com.stayhub.exception.ForbiddenException;
import com.stayhub.exception.ResourceNotFoundException;
import com.stayhub.property.entity.Property;
import com.stayhub.property.enums.PropertyStatus;
import com.stayhub.roomtype.entity.RoomType;
import com.stayhub.roomtype.repository.RoomTypeRepository;
import com.stayhub.user.entity.User;
import com.stayhub.user.enums.Role;
import com.stayhub.user.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final UserRepository userRepository;
    private final BookingMapper bookingMapper;

    public BookingService(
            BookingRepository bookingRepository,
            RoomTypeRepository roomTypeRepository,
            UserRepository userRepository,BookingMapper bookingMapper) {

        this.bookingRepository = bookingRepository;
        this.roomTypeRepository = roomTypeRepository;
        this.userRepository = userRepository;
        this.bookingMapper = bookingMapper;
    }

    public BookingResponseDto createBooking(
            CreateBookingRequestDto request) {

        User tenant = getLoggedInUser();

        if (tenant.getRole() != Role.TENANT) {
            throw new BadRequestException("Only tenants can create bookings");
        }

        RoomType roomType = roomTypeRepository.findById(
                        request.getRoomTypeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room type not found"));

        Property property = roomType.getProperty();

        if (property.getStatus() != PropertyStatus.APPROVED) {
            throw new BadRequestException("Bookings are allowed only for approved properties");
        }

        if (roomType.getAvailableBeds() <= 0) {
            throw new BadRequestException("No beds are available for this room type");
        }

        Booking booking = Booking.builder()
                .tenant(tenant)
                .roomType(roomType)
                .bookingDate(LocalDateTime.now())
                .status(BookingStatus.PENDING)
                .build();

        Booking savedBooking = bookingRepository.save(booking);

        return bookingMapper.mapToResponse(savedBooking);
    }

    private User getLoggedInUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }



    public List<BookingResponseDto> getPendingBookingsForOwner() {

        User owner = getLoggedInUser();

        List<Booking> bookings =
                bookingRepository.findByRoomTypePropertyOwnerIdAndStatus(
                                owner.getId(),
                                BookingStatus.PENDING
                        );

        return bookings.stream()
                .map(bookingMapper::mapToResponse)
                .toList();
    }

    public BookingResponseDto confirmBooking(Long bookingId) {

        User owner = getLoggedInUser();

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        RoomType roomType = booking.getRoomType();

        Property property = roomType.getProperty();

        if (!property.getOwner().getId().equals(owner.getId())) {
            throw new com.stayhub.exception.ForbiddenException("You are not authorized to manage this booking");
        }

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new BadRequestException("Only pending bookings can be confirmed");
        }

        if (roomType.getAvailableBeds() <= 0) {
            throw new BadRequestException("No beds are available");
        }

        booking.setStatus(BookingStatus.CONFIRMED);

        roomType.setAvailableBeds(roomType.getAvailableBeds() - 1);

        roomTypeRepository.save(roomType);

        Booking savedBooking = bookingRepository.save(booking);

        return bookingMapper.mapToResponse(savedBooking);
    }

    public BookingResponseDto rejectBooking(Long bookingId) {

        User owner = getLoggedInUser();

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        Property property = booking.getRoomType().getProperty();

        if (!property.getOwner().getId().equals(owner.getId())) {
            throw new com.stayhub.exception.ForbiddenException("You are not authorized to manage this booking");
        }

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new BadRequestException("Only pending bookings can be rejected");
        }

        booking.setStatus(BookingStatus.REJECTED);

        Booking savedBooking = bookingRepository.save(booking);

        return bookingMapper.mapToResponse(savedBooking);
    }

    public BookingResponseDto cancelBooking(Long bookingId) {

        User tenant = getLoggedInUser();

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (!booking.getTenant().getId().equals(tenant.getId())) {
            throw new ForbiddenException("You are not authorized to cancel this booking");
        }

        if (booking.getStatus() != BookingStatus.PENDING &&
                booking.getStatus() != BookingStatus.CONFIRMED) {

            throw new BadRequestException("Only pending or confirmed bookings can be cancelled");
        }

        if (booking.getStatus() == BookingStatus.CONFIRMED) {

            RoomType roomType = booking.getRoomType();

            roomType.setAvailableBeds(roomType.getAvailableBeds() + 1);

            roomTypeRepository.save(roomType);
        }

        booking.setStatus(BookingStatus.CANCELLED);

        Booking savedBooking = bookingRepository.save(booking);

        return bookingMapper.mapToResponse(savedBooking);
    }

}