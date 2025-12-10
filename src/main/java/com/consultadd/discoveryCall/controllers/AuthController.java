package com.consultadd.discoveryCall.controllers;

import com.consultadd.discoveryCall.dto.UserDto;
import com.consultadd.discoveryCall.dto.auth.AuthRequest;
import com.consultadd.discoveryCall.dto.auth.AuthResponse;
import com.consultadd.discoveryCall.dto.auth.CreateUserDto;
import com.consultadd.discoveryCall.services.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest, HttpServletResponse response) {
        return ResponseEntity.ok(authService.login(authRequest, response));
    }

    @PostMapping("/onboardNewUser")
    public ResponseEntity<UserDto> onboardNewUser(@RequestBody @Valid CreateUserDto createUserRequest) {
        return new ResponseEntity<>(authService.onboardNewUser(createUserRequest), HttpStatus.CREATED);
    }
}
