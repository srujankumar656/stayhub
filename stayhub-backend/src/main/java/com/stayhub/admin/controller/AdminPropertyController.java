package com.stayhub.admin.controller;

import com.stayhub.property.dto.PropertyResponseDto;
import com.stayhub.admin.service.AdminPropertyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/properties")
public class AdminPropertyController {

    private final AdminPropertyService adminPropertyService;

    public AdminPropertyController(
            AdminPropertyService adminPropertyService) {
        this.adminPropertyService = adminPropertyService;
    }

    @GetMapping("/pending")
    public List<PropertyResponseDto> getPendingProperties() {
        return adminPropertyService.getPendingProperties();
    }

    @PutMapping("/{propertyId}/approve")
    public PropertyResponseDto approveProperty(@PathVariable Long propertyId) {

        return adminPropertyService.approveProperty(propertyId);
    }

    @PutMapping("/{propertyId}/reject")
    public PropertyResponseDto rejectProperty(@PathVariable Long propertyId) {

        return adminPropertyService.rejectProperty(propertyId);
    }
}