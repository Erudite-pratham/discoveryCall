package com.consultadd.discoveryCall.services.impl;

import com.consultadd.discoveryCall.dto.UserDto;
import com.consultadd.discoveryCall.entities.UserEntity;
import com.consultadd.discoveryCall.repositories.UserRepository;
import com.consultadd.discoveryCall.services.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserDto getMyProfile() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // Principal may be a username (String) or UserDetails depending on your filter
        String email;
        Object principal = auth.getPrincipal();
        if (principal instanceof UserDetails) {
            email = ((UserDetails) principal).getUsername();
        } else {
            // often the principal is the username (String) because we set it that way in the filter
            email = String.valueOf(principal);
        }

        UserEntity user = userRepository.findByEmail(email).get();

        return modelMapper.map(user, UserDto.class);
    }

}
