package com.stayhub.roomtype.dto;

import com.stayhub.roomtype.enums.RoomCategory;
import com.stayhub.roomtype.enums.SharingType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoomTypeResponseDto {

    private Long id;

    private SharingType sharingType;

    private RoomCategory roomCategory;

    private BigDecimal rent;

    private Integer totalBeds;

    private Integer availableBeds;

}
