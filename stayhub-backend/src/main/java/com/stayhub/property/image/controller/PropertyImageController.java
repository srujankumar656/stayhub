package com.stayhub.property.image.controller;

import com.stayhub.property.image.dto.PropertyImageResponseDto;
import com.stayhub.property.image.service.PropertyImageService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/properties/{propertyId}/images")
public class PropertyImageController {

    private final PropertyImageService propertyImageService;

    public PropertyImageController(PropertyImageService propertyImageService) {
        this.propertyImageService = propertyImageService;
    }

    @PostMapping
    public PropertyImageResponseDto uploadImage(@PathVariable Long propertyId,
            @RequestParam("image") MultipartFile image) throws IOException {

        return propertyImageService.uploadImage(propertyId, image);
    }

    @DeleteMapping("/{imageId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteImage(@PathVariable Long propertyId, @PathVariable Long imageId) throws IOException {

        propertyImageService.deleteImage(propertyId, imageId);
    }

    @GetMapping
    public List<PropertyImageResponseDto> getImages(@PathVariable Long propertyId) {

        return propertyImageService.getImagesByProperty(propertyId);
    }

    @PutMapping("/{imageId}/primary")
    public PropertyImageResponseDto setPrimaryImage(@PathVariable Long propertyId, @PathVariable Long imageId) {

        return propertyImageService.setPrimaryImage(propertyId, imageId);
    }
}