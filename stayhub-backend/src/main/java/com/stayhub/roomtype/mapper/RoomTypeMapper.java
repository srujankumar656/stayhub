package com.stayhub.roomtype.mapper;

import com.stayhub.roomtype.dto.RoomTypeResponseDto;
import com.stayhub.roomtype.entity.RoomType;
import org.springframework.stereotype.Component;

@Component
public class RoomTypeMapper {

    public RoomTypeResponseDto toResponseDto(RoomType roomType) {

        return RoomTypeResponseDto.builder()
                .id(roomType.getId())
                .sharingType(roomType.getSharingType())
                .roomCategory(roomType.getRoomCategory())
                .rent(roomType.getRent())
                .totalBeds(roomType.getTotalBeds())
                .availableBeds(roomType.getAvailableBeds())
                .build();
    }
}
