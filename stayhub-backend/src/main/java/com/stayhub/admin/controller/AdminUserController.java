package com.stayhub.admin.controller;

import com.stayhub.admin.dto.AdminUserResponseDto;
import com.stayhub.admin.service.AdminUserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final AdminUserService adminUserService;

    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    @GetMapping("/tenants")
    public List<AdminUserResponseDto> getAllTenants() {
        return adminUserService.getAllTenants();
    }

    @PutMapping("/{userId}/promote-owner")
    public String promoteToOwner(@PathVariable Long userId) {

        adminUserService.promoteToOwner(userId);

        return "User promoted to OWNER successfully";
    }
}