package com.stayhub.user.controller;

import com.stayhub.user.dto.RegisterUserRequestDto;
import com.stayhub.user.dto.UserResponseDto;
import com.stayhub.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {

        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponseDto registerUser(@Valid @RequestBody RegisterUserRequestDto request) {
        return userService.registerUser(request);
    }


}
