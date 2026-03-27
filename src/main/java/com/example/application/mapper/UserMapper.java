package com.example.application.mapper;

import com.example.application.dto.UserDto;
import com.example.application.entity.AppUser;

public final class UserMapper {

    private UserMapper() {
    }

    public static UserDto toDto(AppUser user) {
        return new UserDto(user.getId(), user.getFullName(), user.getEmail());
    }
}
