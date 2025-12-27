package com.example.clothingstore.service;

import com.example.clothingstore.dto.request.RegisterDto;
import com.example.clothingstore.dto.response.UserDto;

public interface UserService {
    UserDto register(RegisterDto dto);
}
