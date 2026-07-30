package com.stayhub.property.dto;

import com.stayhub.property.enums.PropertyStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PropertySummaryResponseDto {

    private Long id;

    private String propertyName;

    private String city;

    private String state;

    private PropertyStatus status;

}
