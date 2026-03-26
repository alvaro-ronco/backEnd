package com.daw.quickShip.v2.DTOs;

import com.daw.quickShip.v2.entities.User;
import com.daw.quickShip.v2.entities.security.Role;

import java.util.Set;

/**
 * DTO for creating a new user.
 */
public record RegisterCredentialsDTO(
        String username,
        String password,
        User user,
        Set<Role> roles
) {}