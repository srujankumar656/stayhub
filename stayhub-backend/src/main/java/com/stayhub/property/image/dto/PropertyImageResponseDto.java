package com.stayhub.property.image.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PropertyImageResponseDto {

    private Long id;

    private String imageUrl;

    private Boolean primaryImage;

}
