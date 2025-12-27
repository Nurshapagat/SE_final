package com.example.clothingstore.service;

import com.example.clothingstore.dto.request.RegisterDto;
import com.example.clothingstore.model.Role;
import com.example.clothingstore.repository.RoleRepository;
import com.example.clothingstore.repository.UserRepository;
import com.example.clothingstore.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private final UserRepository userRepository = Mockito.mock(UserRepository.class);
    private final RoleRepository roleRepository = Mockito.mock(RoleRepository.class);
    private final PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);

    private final UserService service =
            new UserServiceImpl(userRepository, roleRepository, passwordEncoder);

    @Test
    void register_success() {
        RegisterDto dto = new RegisterDto();
        dto.fullName = "Aruzhan K";
        dto.email = "aru@gmail.com";
        dto.password = "12345";

        Role role = new Role("USER");

        Mockito.when(roleRepository.findByName("USER"))
                .thenReturn(Optional.of(role));
        Mockito.when(passwordEncoder.encode(dto.password))
                .thenReturn("encoded");

        assertDoesNotThrow(() -> service.register(dto));
    }
}
