package com.example.clothingstore.service.impl;

import com.example.clothingstore.dto.request.RegisterDto;
import com.example.clothingstore.dto.response.UserDto;
import com.example.clothingstore.model.Role;
import com.example.clothingstore.model.User;
import com.example.clothingstore.repository.RoleRepository;
import com.example.clothingstore.repository.UserRepository;
import com.example.clothingstore.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDto register(RegisterDto dto) {
        Role userRole = roleRepository.findByName("USER").orElseThrow();

        User user = new User();
        user.setFullName(dto.fullName);
        user.setEmail(dto.email);
        user.setPassword(passwordEncoder.encode(dto.password));
        user.setRoles(Set.of(userRole));

        userRepository.save(user);

        UserDto response = new UserDto();
        response.id = user.getId();
        response.fullName = user.getFullName();
        response.email = user.getEmail();
        response.roles = user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toSet());

        return response;
    }
}
