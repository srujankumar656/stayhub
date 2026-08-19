package com.stayhub.admin.service;

import com.stayhub.admin.dto.AdminUserResponseDto;
import com.stayhub.exception.BadRequestException;
import com.stayhub.exception.ResourceNotFoundException;
import com.stayhub.user.entity.User;
import com.stayhub.user.enums.Role;
import com.stayhub.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminUserService {

    private final UserRepository userRepository;

    public AdminUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<AdminUserResponseDto> getAllTenants() {

        return userRepository.findByRole(Role.TENANT)
                .stream()
                .map(user -> AdminUserResponseDto.builder()
                        .id(user.getId())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .email(user.getEmail())
                        .phone(user.getPhone())
                        .role(user.getRole())
                        .build())
                .toList();
    }

    public void promoteToOwner(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (user.getRole() != Role.TENANT) {
            throw new BadRequestException("Only TENANT users can be promoted to OWNER");
        }

        user.setRole(Role.OWNER);

        userRepository.save(user);
    }
}