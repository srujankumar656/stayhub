package com.stayhub.property.mapper;

import com.stayhub.property.dto.PropertyDetailsResponseDto;
import com.stayhub.property.entity.Property;
import com.stayhub.property.image.entity.PropertyImage;
import com.stayhub.property.image.mapper.PropertyImageMapper;
import com.stayhub.roomtype.entity.RoomType;
import com.stayhub.roomtype.mapper.RoomTypeMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PropertyMapper {

    private final RoomTypeMapper roomTypeMapper;
    private final PropertyImageMapper propertyImageMapper;

    public PropertyMapper(
            RoomTypeMapper roomTypeMapper,
            PropertyImageMapper propertyImageMapper) {

        this.roomTypeMapper = roomTypeMapper;
        this.propertyImageMapper = propertyImageMapper;
    }

    public PropertyDetailsResponseDto toDetailsResponseDto(Property property, List<RoomType> roomTypes,
            List<PropertyImage> images) {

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

                .roomTypes(
                        roomTypes.stream()
                                .map(roomTypeMapper::toResponseDto)
                                .toList()
                )

                .images(
                        images.stream()
                                .map(propertyImageMapper::toResponseDto)
                                .toList()
                )

                .build();
    }
}
