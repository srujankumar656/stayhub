package com.stayhub.booking.dto;

import com.stayhub.booking.enums.BookingStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class BookingResponseDto {

    private Long id;

    private Long roomTypeId;

    private Long propertyId;

    private String propertyName;

    private BookingStatus status;

    private LocalDateTime bookingDate;
}