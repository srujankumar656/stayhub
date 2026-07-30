package com.stayhub.property.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreatePropertyRequestDto {

    @NotBlank(message = "Property name is required")
    private String propertyName;

    private String description;

    @NotBlank(message = "Address name is required")
    private String address;

    @NotBlank(message = "City name is required")
    private String city;

    @NotBlank(message = "State name is required")
    private String state;

    @NotBlank(message = "Pincode name is required")
    private String pincode;

    private Boolean wifi;

    private Boolean food;

    private Boolean washingMachine;

    private Boolean tv;

    private Boolean locker;

    private Boolean parking;

    private Boolean security;

    private Boolean water24Hours;
}
