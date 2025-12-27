package com.example.clothingstore.controller;

import com.example.clothingstore.dto.request.RegisterDto;
import com.example.clothingstore.dto.response.UserDto;
import com.example.clothingstore.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserDto register(@RequestBody RegisterDto dto) {
        return userService.register(dto);
    }
}
