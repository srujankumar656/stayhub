package com.stayhub.roomtype.service;

import com.stayhub.property.entity.Property;
import com.stayhub.property.repository.PropertyRepository;
import com.stayhub.roomtype.dto.CreateRoomTypeRequestDto;
import com.stayhub.roomtype.dto.RoomTypeResponseDto;
import com.stayhub.roomtype.entity.RoomType;
import com.stayhub.roomtype.repository.RoomTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class RoomTypeService {

    private final RoomTypeRepository roomTypeRepository;
    private final PropertyRepository propertyRepository;

    public RoomTypeService(RoomTypeRepository roomTypeRepository, PropertyRepository propertyRepository) {
        this.roomTypeRepository = roomTypeRepository;
        this.propertyRepository = propertyRepository;
    }

    public RoomTypeResponseDto addRoomType(Long propertyId, CreateRoomTypeRequestDto request){

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        RoomType roomType = RoomType.builder()
                .property(property)
                .sharingType(request.getSharingType())
                .roomCategory(request.getRoomCategory())
                .rent(request.getRent())
                .totalBeds(request.getTotalBeds())
                .availableBeds(request.getTotalBeds())
                .build();

        RoomType savedRoomType = roomTypeRepository.save(roomType);

        return RoomTypeResponseDto.builder()
                .id(savedRoomType.getId())
                .sharingType(savedRoomType.getSharingType())
                .roomCategory(savedRoomType.getRoomCategory())
                .rent(savedRoomType.getRent())
                .totalBeds(savedRoomType.getTotalBeds())
                .availableBeds(savedRoomType.getAvailableBeds())
                .build();
    }

    public List<RoomTypeResponseDto> getRoomTypesByProperty(Long propertyId){

        List<RoomType> roomTypes = roomTypeRepository.findByPropertyId(propertyId);

        return roomTypes.stream()
                .map(roomType -> RoomTypeResponseDto.builder()
                        .id(roomType.getId())
                        .sharingType(roomType.getSharingType())
                        .roomCategory(roomType.getRoomCategory())
                        .rent(roomType.getRent())
                        .totalBeds(roomType.getTotalBeds())
                        .availableBeds(roomType.getAvailableBeds())
                        .build())
                .toList();
    }


    public RoomTypeResponseDto updateRoomType(Long roomTypeId, CreateRoomTypeRequestDto request){

        RoomType roomType = roomTypeRepository.findById(roomTypeId)
                .orElseThrow(() -> new RuntimeException("RoomType not Found"));


        roomType.setSharingType(request.getSharingType());
        roomType.setRoomCategory(request.getRoomCategory());
        roomType.setRent(request.getRent());
        roomType.setTotalBeds(request.getTotalBeds());
        roomType.setAvailableBeds(request.getTotalBeds());

        RoomType updatedRoomType = roomTypeRepository.save(roomType);

        return RoomTypeResponseDto.builder()
                .id(updatedRoomType.getId())
                .sharingType(updatedRoomType.getSharingType())
                .roomCategory(updatedRoomType.getRoomCategory())
                .rent(updatedRoomType.getRent())
                .totalBeds(updatedRoomType.getTotalBeds())
                .availableBeds(updatedRoomType.getAvailableBeds())
                .build();
    }

    public void deleteRoomType(Long roomTypeId) {

        RoomType roomType = roomTypeRepository.findById(roomTypeId)
                .orElseThrow(() -> new RuntimeException("Room Type not found"));

        roomTypeRepository.delete(roomType);
    }
}
