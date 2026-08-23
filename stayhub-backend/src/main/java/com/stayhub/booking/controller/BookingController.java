package com.stayhub.booking.controller;

import com.stayhub.booking.dto.BookingResponseDto;
import com.stayhub.booking.dto.CreateBookingRequestDto;
import com.stayhub.booking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public BookingResponseDto createBooking(
            @Valid @RequestBody CreateBookingRequestDto request) {

        return bookingService.createBooking(request);
    }

    @GetMapping("/owner/pending")
    public java.util.List<BookingResponseDto> getPendingBookingsForOwner() {

        return bookingService.getPendingBookingsForOwner();
    }

    @PutMapping("/{bookingId}/confirm")
    public BookingResponseDto confirmBooking(@PathVariable Long bookingId) {

        return bookingService.confirmBooking(bookingId);
    }

    @PutMapping("/{bookingId}/reject")
    public BookingResponseDto rejectBooking(@PathVariable Long bookingId) {

        return bookingService.rejectBooking(bookingId);
    }

    @PutMapping("/{bookingId}/cancel")
    public BookingResponseDto cancelBooking(@PathVariable Long bookingId) {

        return bookingService.cancelBooking(bookingId);
    }

}