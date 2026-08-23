package com.stayhub.booking.mapper;

import com.stayhub.booking.dto.BookingResponseDto;
import com.stayhub.booking.entity.Booking;
import com.stayhub.property.entity.Property;
import com.stayhub.roomtype.entity.RoomType;
import org.springframework.stereotype.Component;

@Component
public class BookingMapper {

    public BookingResponseDto mapToResponse(Booking booking) {

        RoomType roomType = booking.getRoomType();
        Property property = roomType.getProperty();

        return BookingResponseDto.builder()
                .id(booking.getId())
                .roomTypeId(roomType.getId())
                .propertyId(property.getId())
                .propertyName(property.getPropertyName())
                .status(booking.getStatus())
                .bookingDate(booking.getBookingDate())
                .build();
    }
}
