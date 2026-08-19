package com.stayhub.roomtype.service;

import com.stayhub.exception.BadRequestException;
import com.stayhub.exception.ForbiddenException;
import com.stayhub.exception.ResourceNotFoundException;
import com.stayhub.property.entity.Property;
import com.stayhub.property.enums.PropertyStatus;
import com.stayhub.property.repository.PropertyRepository;
import com.stayhub.roomtype.dto.CreateRoomTypeRequestDto;
import com.stayhub.roomtype.dto.RoomTypeResponseDto;
import com.stayhub.roomtype.entity.RoomType;
import com.stayhub.roomtype.repository.RoomTypeRepository;
import org.springframework.stereotype.Service;
import com.stayhub.user.entity.User;
import com.stayhub.user.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

@Service
public class RoomTypeService {

    private final RoomTypeRepository roomTypeRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public RoomTypeService(RoomTypeRepository roomTypeRepository, PropertyRepository propertyRepository, UserRepository userRepository) {
        this.roomTypeRepository = roomTypeRepository;
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }


    private User getLoggedInUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }


    public RoomTypeResponseDto addRoomType(Long propertyId, CreateRoomTypeRequestDto request){

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        User loggedInUser = getLoggedInUser();

        if (!property.getOwner().getId().equals(loggedInUser.getId())) {

            throw new ForbiddenException("You are not authorized to modify this property");
        }
        if (property.getStatus() != PropertyStatus.APPROVED) {

            throw new BadRequestException("Room types can only be added to approved properties");
        }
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
                .orElseThrow(() -> new ResourceNotFoundException("RoomType not Found"));

            User loggedInUser = getLoggedInUser();

            Property property = roomType.getProperty();

            if (!property.getOwner().getId().equals(loggedInUser.getId())) {

                throw new ForbiddenException("You are not authorized to modify this room type");
            }
            if (property.getStatus() != PropertyStatus.APPROVED) {

                throw new BadRequestException("Room types can only be modified to approved properties");
            }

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
                    .orElseThrow(() -> new ResourceNotFoundException("Room Type not found"));

            User loggedInUser = getLoggedInUser();

            Property property = roomType.getProperty();

            if (!property.getOwner().getId().equals(loggedInUser.getId())) {

                throw new ForbiddenException("You are not authorized to delete this room type");
            }

            if (property.getStatus() != PropertyStatus.APPROVED) {

                throw new BadRequestException("Room types can only be deleted/modified to approved properties");
            }

            roomTypeRepository.delete(roomType);
        }
}
