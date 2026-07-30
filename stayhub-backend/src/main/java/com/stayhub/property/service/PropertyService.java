package com.stayhub.property.service;

import com.stayhub.property.dto.CreatePropertyRequestDto;
import com.stayhub.property.dto.PropertyDetailsResponseDto;
import com.stayhub.property.dto.PropertyResponseDto;
import com.stayhub.property.dto.PropertySummaryResponseDto;
import com.stayhub.property.entity.Property;
import com.stayhub.property.enums.PropertyStatus;
import com.stayhub.property.repository.PropertyRepository;
import com.stayhub.roomtype.dto.RoomTypeResponseDto;
import com.stayhub.roomtype.entity.RoomType;
import com.stayhub.roomtype.repository.RoomTypeRepository;
import com.stayhub.user.entity.User;
import com.stayhub.user.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final UserRepository userRepository;

    public PropertyService(PropertyRepository propertyRepository, RoomTypeRepository roomTypeRepository, UserRepository userRepository) {
        this.propertyRepository = propertyRepository;
        this.roomTypeRepository = roomTypeRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentLoggedInUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public PropertyResponseDto createProperty(CreatePropertyRequestDto request){

        Property property = Property.builder()
                .propertyName(request.getPropertyName())
                .description(request.getDescription())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .pincode(request.getPincode())
                .wifi(request.getWifi())
                .food(request.getFood())
                .washingMachine(request.getWashingMachine())
                .tv(request.getTv())
                .locker(request.getLocker())
                .parking(request.getParking())
                .security(request.getSecurity())
                .water24Hours(request.getWater24Hours())
                .status(PropertyStatus.PENDING_APPROVAL)
                .owner(getCurrentLoggedInUser())
                .build();

        Property savedProperty = propertyRepository.save(property);

        return PropertyResponseDto.builder()
                .id(savedProperty.getId())
                .propertyName(savedProperty.getPropertyName())
                .city(savedProperty.getCity())
                .state(savedProperty.getState())
                .status(savedProperty.getStatus())
                .build();

    }


    public PropertyDetailsResponseDto getPropertyById(Long propertyId) {

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        List<RoomType> roomTypes = roomTypeRepository.findByPropertyId(propertyId);

        List<RoomTypeResponseDto> roomTypeResponses = roomTypes.stream()
                .map(roomType -> RoomTypeResponseDto.builder()
                        .id(roomType.getId())
                        .sharingType(roomType.getSharingType())
                        .roomCategory(roomType.getRoomCategory())
                        .rent(roomType.getRent())
                        .totalBeds(roomType.getTotalBeds())
                        .availableBeds(roomType.getAvailableBeds())
                        .build())
                .toList();

        return PropertyDetailsResponseDto.builder()
                .id(property.getId())
                .propertyName(property.getPropertyName())
                .description(property.getDescription())
                .address(property.getAddress())
                .city(property.getCity())
                .state(property.getState())
                .pincode(property.getPincode())
                .wifi(property.getWifi())
                .food(property.getFood())
                .washingMachine(property.getWashingMachine())
                .tv(property.getTv())
                .locker(property.getLocker())
                .parking(property.getParking())
                .security(property.getSecurity())
                .water24Hours(property.getWater24Hours())
                .status(property.getStatus())
                .roomTypes(roomTypeResponses)
                .build();
    }

    public List<PropertySummaryResponseDto> getAllProperties(){

        List<Property> properties = propertyRepository.findAll();

        return properties.stream()
                .map(property -> PropertySummaryResponseDto.builder()
                        .id(property.getId())
                        .propertyName(property.getPropertyName())
                        .city(property.getCity())
                        .state(property.getState())
                        .status(property.getStatus())
                        .build())
                .toList();
    }


    public PropertyResponseDto updateProperty(Long propertyId, CreatePropertyRequestDto request){

       Property property = propertyRepository.findById(propertyId)
               .orElseThrow( ()->new RuntimeException("Property not Found"));

        property.setPropertyName(request.getPropertyName());
        property.setDescription(request.getDescription());
        property.setAddress(request.getAddress());
        property.setCity(request.getCity());
        property.setState(request.getState());
        property.setPincode(request.getPincode());

        property.setWifi(request.getWifi());
        property.setFood(request.getFood());
        property.setWashingMachine(request.getWashingMachine());
        property.setTv(request.getTv());
        property.setLocker(request.getLocker());
        property.setParking(request.getParking());
        property.setSecurity(request.getSecurity());
        property.setWater24Hours(request.getWater24Hours());

        Property updatedProperty = propertyRepository.save(property);

        return PropertyResponseDto.builder()
                .id(updatedProperty.getId())
                .propertyName(updatedProperty.getPropertyName())
                .city(updatedProperty.getCity())
                .state(updatedProperty.getState())
                .status(updatedProperty.getStatus())
                .build();

    }

    public void deleteProperty(Long propertyId) {

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        propertyRepository.delete(property);
    }


}
