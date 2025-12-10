package com.consultadd.discoveryCall.services.impl;

import com.consultadd.discoveryCall.dto.UserDto;
import com.consultadd.discoveryCall.dto.auth.AuthRequest;
import com.consultadd.discoveryCall.dto.auth.AuthResponse;
import com.consultadd.discoveryCall.dto.auth.CreateUserDto;
import com.consultadd.discoveryCall.entities.UserEntity;
import com.consultadd.discoveryCall.entities.enums.RoleType;
import com.consultadd.discoveryCall.exceptions.ResourceAlreadyExistsException;
import com.consultadd.discoveryCall.repositories.UserRepository;
import com.consultadd.discoveryCall.services.AuthService;
import com.consultadd.discoveryCall.security.JwtUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public AuthResponse login(AuthRequest authRequest, HttpServletResponse response) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
        );

        UserEntity user = userRepository.findByEmail(authRequest.getEmail()).get();
        String token = jwtUtil.generateToken(user.getEmail());

        // Create cookie
        ResponseCookie cookie = ResponseCookie.from("token", token)
                .httpOnly(true)       // JS cannot read cookie
                .secure(false)         // use true in prod (HTTPS). For local, set to false.
                .sameSite("Lax")      // "None" if frontend is on different domain (requires https)
                .path("/")            // sent for all endpoints
                .maxAge(Duration.ofDays(30))
                .build();

        // Add cookie header
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        // OPTIONAL: You can return anything (token OR just a message)
        return new AuthResponse("Login successful");
    }


    @Override
    public UserDto onboardNewUser(CreateUserDto request) {
        if (userRepository.existsByEmail(request.getEmail()))
            throw new ResourceAlreadyExistsException("User already exists with email: " + request.getEmail());

        // Map incoming DTO
        UserEntity userEntity = modelMapper.map(request, UserEntity.class);
        userEntity.setPassword(passwordEncoder.encode(request.getPassword()));
        userEntity.setRole(RoleType.ROLE_USER);

        // ★ Get currently logged-in admin email
        String adminEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        userEntity.setOnboardedBy(adminEmail);

        // Save user
        return modelMapper.map(userRepository.save(userEntity), UserDto.class);
    }

}
