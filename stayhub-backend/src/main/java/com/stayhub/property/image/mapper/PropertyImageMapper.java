package com.stayhub.property.image.mapper;

import com.stayhub.property.image.dto.PropertyImageResponseDto;
import com.stayhub.property.image.entity.PropertyImage;
import org.springframework.stereotype.Component;

@Component
public class PropertyImageMapper {

    public PropertyImageResponseDto toResponseDto(PropertyImage propertyImage){

        return PropertyImageResponseDto.builder()
                .id(propertyImage.getId())
                .imageUrl(propertyImage.getImageUrl())
                .primaryImage(propertyImage.getPrimaryImage())
                .build();
    }
}
