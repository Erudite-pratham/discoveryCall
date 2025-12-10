package com.consultadd.discoveryCall.services;

import com.consultadd.discoveryCall.dto.UserDto;
import com.consultadd.discoveryCall.dto.auth.AuthRequest;
import com.consultadd.discoveryCall.dto.auth.AuthResponse;
import com.consultadd.discoveryCall.dto.auth.CreateUserDto;
import jakarta.servlet.http.HttpServletResponse;

public interface AuthService {

    AuthResponse login(AuthRequest authRequest, HttpServletResponse response);

    UserDto onboardNewUser(CreateUserDto request);
}
