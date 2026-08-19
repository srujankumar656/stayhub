package com.stayhub.property.controller;

import com.stayhub.property.dto.CreatePropertyRequestDto;
import com.stayhub.property.dto.PropertyDetailsResponseDto;
import com.stayhub.property.dto.PropertyResponseDto;
import com.stayhub.property.dto.PropertySummaryResponseDto;
import com.stayhub.property.service.PropertyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @PostMapping
    public PropertyResponseDto createProperty(@Valid @RequestBody CreatePropertyRequestDto request) {
        return propertyService.createProperty(request);
    }

    @GetMapping("/{propertyId}")
    public PropertyDetailsResponseDto getPropertyById(@PathVariable Long propertyId){
        return propertyService.getPropertyById(propertyId);
    }

    @GetMapping
    public List<PropertySummaryResponseDto> getAllProperties() {
        return propertyService.getAllProperties();
    }

    @PutMapping("/{propertyId}")
    public PropertyResponseDto updateProperty(@PathVariable Long propertyId,@Valid @RequestBody CreatePropertyRequestDto request){
        return propertyService.updateProperty(propertyId, request);
    }

    @DeleteMapping("/{propertyId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProperty(@PathVariable Long propertyId) {

        propertyService.deleteProperty(propertyId);
    }

    @GetMapping("/search")
    public List<PropertySummaryResponseDto> searchProperties(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state) {

        return propertyService.searchProperties(city, state);
    }
}
