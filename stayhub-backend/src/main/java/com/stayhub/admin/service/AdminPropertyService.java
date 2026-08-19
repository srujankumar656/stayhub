package com.stayhub.admin.service;

import com.stayhub.exception.BadRequestException;
import com.stayhub.exception.ResourceNotFoundException;
import com.stayhub.property.dto.PropertyResponseDto;
import com.stayhub.property.entity.Property;
import com.stayhub.property.enums.PropertyStatus;
import com.stayhub.property.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminPropertyService {

    private final PropertyRepository propertyRepository;

    public AdminPropertyService(
            PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    public List<PropertyResponseDto> getPendingProperties() {

        return propertyRepository
                .findByStatus(PropertyStatus.PENDING_APPROVAL)
                .stream()
                .map(property -> PropertyResponseDto.builder()
                        .id(property.getId())
                        .propertyName(property.getPropertyName())
                        .city(property.getCity())
                        .state(property.getState())
                        .status(property.getStatus())
                        .build())
                .toList();
    }

    public PropertyResponseDto approveProperty(Long propertyId) {

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        if (property.getStatus() != PropertyStatus.PENDING_APPROVAL) {
            throw new BadRequestException("Only pending properties can be approved");
        }

        property.setStatus(PropertyStatus.APPROVED);

        Property savedProperty = propertyRepository.save(property);

        return mapToResponse(savedProperty);
    }

    public PropertyResponseDto rejectProperty(Long propertyId) {

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));


        if (property.getStatus() != PropertyStatus.PENDING_APPROVAL) {
            throw new BadRequestException("Only pending properties can be rejected");
        }

        property.setStatus(PropertyStatus.REJECTED);

        Property savedProperty = propertyRepository.save(property);

        return mapToResponse(savedProperty);
    }

    private PropertyResponseDto mapToResponse(Property property) {

        return PropertyResponseDto.builder()
                .id(property.getId())
                .propertyName(property.getPropertyName())
                .city(property.getCity())
                .state(property.getState())
                .status(property.getStatus())
                .build();
    }
}