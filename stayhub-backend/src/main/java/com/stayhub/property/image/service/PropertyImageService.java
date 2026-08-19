package com.stayhub.property.image.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.stayhub.exception.ForbiddenException;
import com.stayhub.exception.ResourceNotFoundException;
import com.stayhub.property.entity.Property;
import com.stayhub.property.enums.PropertyStatus;
import com.stayhub.property.image.dto.PropertyImageResponseDto;
import com.stayhub.property.image.entity.PropertyImage;
import com.stayhub.property.image.repository.PropertyImageRepository;
import com.stayhub.property.repository.PropertyRepository;
import com.stayhub.user.entity.User;
import com.stayhub.user.repository.UserRepository;
import com.stayhub.exception.BadRequestException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class PropertyImageService {

    private final Cloudinary cloudinary;
    private final PropertyRepository propertyRepository;
    private final PropertyImageRepository propertyImageRepository;
    private final UserRepository userRepository;

    public PropertyImageService(
            Cloudinary cloudinary,
            PropertyRepository propertyRepository,
            PropertyImageRepository propertyImageRepository,
            UserRepository userRepository) {

        this.cloudinary = cloudinary;
        this.propertyRepository = propertyRepository;
        this.propertyImageRepository = propertyImageRepository;
        this.userRepository = userRepository;
    }

    public PropertyImageResponseDto uploadImage(Long propertyId, MultipartFile image) throws IOException {

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        if (property.getStatus() != PropertyStatus.APPROVED) {
            throw new BadRequestException("Images can only be uploaded to approved properties");
        }

        checkOwner(property);

        if (image.isEmpty()) {
            throw new BadRequestException("Please upload an image");
        }

        String contentType = image.getContentType();

        if (contentType == null || !(contentType.equals("image/jpeg") ||
                contentType.equals("image/png") ||
                contentType.equals("image/webp"))) {

            throw new BadRequestException("Only JPG, PNG and WEBP images are allowed");
        }

        Map<String, Object> uploadResult = cloudinary.uploader().upload(
                image.getBytes(),
                ObjectUtils.emptyMap()
                );

        String imageUrl = uploadResult.get("secure_url").toString();

        String publicId = uploadResult.get("public_id").toString();

        boolean isFirstImage = propertyImageRepository
                        .findByPropertyId(propertyId)
                        .isEmpty();

        PropertyImage propertyImage = PropertyImage.builder()
                .imageUrl(imageUrl)
                .publicId(publicId)
                .primaryImage(isFirstImage)
                .property(property)
                .build();

        PropertyImage savedImage = propertyImageRepository.save(propertyImage);

        return PropertyImageResponseDto.builder()
                .id(savedImage.getId())
                .imageUrl(savedImage.getImageUrl())
                .primaryImage(savedImage.getPrimaryImage())
                .build();
    }

    private void checkOwner(Property property) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User loggedInUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!property.getOwner().getId().equals(loggedInUser.getId())) {

            throw new ForbiddenException("You are not authorized to modify this property");
        }


    }

    public void deleteImage(Long propertyId, Long imageId) throws IOException {

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        if (property.getStatus() != PropertyStatus.APPROVED) {
            throw new BadRequestException("Images can only be deleted for approved properties");
        }

        checkOwner(property);

        PropertyImage propertyImage = propertyImageRepository.findById(imageId)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found"));

        if (!propertyImage.getProperty().getId().equals(propertyId)) {
            throw new ResourceNotFoundException("Image does not belong to this property");
        }

        cloudinary.uploader().destroy(
                propertyImage.getPublicId(),
                ObjectUtils.emptyMap()
        );

        propertyImageRepository.delete(propertyImage);
    }

    public List<PropertyImageResponseDto> getImagesByProperty(Long propertyId) {

        propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        List<PropertyImage> images = propertyImageRepository.findByPropertyId(propertyId);

        return images.stream()
                .map(image -> PropertyImageResponseDto.builder()
                        .id(image.getId())
                        .imageUrl(image.getImageUrl())
                        .primaryImage(image.getPrimaryImage())
                        .build())
                .toList();
    }

    public PropertyImageResponseDto setPrimaryImage(Long propertyId, Long imageId) {

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        if (property.getStatus() != PropertyStatus.APPROVED) {
            throw new BadRequestException("Images can only be modified for approved properties");
        }


        // Only property owner can change primary image
        checkOwner(property);

        PropertyImage selectedImage = propertyImageRepository.findById(imageId)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found"));

        // Make sure image belongs to this property
        if (!selectedImage.getProperty().getId().equals(propertyId)) {
            throw new ResourceNotFoundException("Image does not belong to this property");
        }

        // Remove primary status from all images
        List<PropertyImage> images = propertyImageRepository.findByPropertyId(propertyId);

        images.forEach(image -> image.setPrimaryImage(false));

        // Make selected image primary
        selectedImage.setPrimaryImage(true);

        propertyImageRepository.saveAll(images);
        PropertyImage savedImage = propertyImageRepository.save(selectedImage);

        return PropertyImageResponseDto.builder()
                .id(savedImage.getId())
                .imageUrl(savedImage.getImageUrl())
                .primaryImage(savedImage.getPrimaryImage())
                .build();
    }
}