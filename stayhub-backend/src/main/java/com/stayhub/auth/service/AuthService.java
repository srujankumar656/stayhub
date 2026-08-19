package com.stayhub.auth.service;

import com.stayhub.auth.dto.LoginRequestDto;
import com.stayhub.auth.dto.LoginResponseDto;
import com.stayhub.exception.BadRequestException;
import com.stayhub.security.JwtService;
import com.stayhub.user.entity.User;
import com.stayhub.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponseDto login(LoginRequestDto request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new BadRequestException("Invalid Email"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new BadRequestException("Invalid Password");
        }

        String token = jwtService.generateToken(user);

        return new LoginResponseDto(token);
    }
}
