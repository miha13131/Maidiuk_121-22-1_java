package com.example.application.service;

import com.example.application.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto create(UserDto userDto);
    List<UserDto> getAll();
    UserDto getById(Long id);
    UserDto update(Long id, UserDto userDto);
    void delete(Long id);
}
