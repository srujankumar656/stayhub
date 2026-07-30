package com.stayhub.roomtype.dto;

import com.stayhub.roomtype.enums.RoomCategory;
import com.stayhub.roomtype.enums.SharingType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateRoomTypeRequestDto {

    @NotNull(message = "Sharing type is required")
    private SharingType sharingType;

    @NotNull(message = "Room category is required")
    private RoomCategory roomCategory;

    @NotNull(message = "Rent is required")
    @DecimalMin(value = "1.0", message = "Rent must be greater than 0")
    private BigDecimal rent;

    @NotNull(message = "Total beds is required")
    @Min(value = 1, message = "Total beds must be greater than 0")
    private Integer totalBeds;
}
