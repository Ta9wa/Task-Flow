package com.taskflow.api.dto;

import java.util.Set;

public record UserDto(
        Long id,
        String email,
        String fullName,
        Set<RoleDto> roles
) {}
