package com.stayhub.booking.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateBookingRequestDto {

    @NotNull(message = "Room type is required")
    private Long roomTypeId;
}