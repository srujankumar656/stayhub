package com.stayhub.property.dto;

import com.stayhub.roomtype.enums.RoomCategory;
import com.stayhub.roomtype.enums.SharingType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PropertySearchRequestDto {

    private String city;
    private String state;

    private BigDecimal minRent;
    private BigDecimal maxRent;

    private SharingType sharingType;
    private RoomCategory roomCategory;
}