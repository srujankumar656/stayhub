package com.stayhub.property.dto;

import com.stayhub.property.enums.PropertyStatus;
import com.stayhub.property.image.dto.PropertyImageResponseDto;
import com.stayhub.roomtype.dto.RoomTypeResponseDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PropertyDetailsResponseDto {

    private Long id;

    private String propertyName;
    private String description;
    private String address;
    private String city;
    private String state;
    private String pincode;

    private Boolean wifi;
    private Boolean food;
    private Boolean washingMachine;
    private Boolean tv;
    private Boolean locker;
    private Boolean parking;
    private Boolean security;
    private Boolean water24Hours;

    private PropertyStatus status;

    private List<RoomTypeResponseDto> roomTypes;

    private List<PropertyImageResponseDto> images;
}
