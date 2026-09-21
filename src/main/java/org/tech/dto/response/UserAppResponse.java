package org.tech.dto.response;

import org.tech.entity.enums.Role;

import java.time.Instant;
import java.util.UUID;

public record UserAppResponse(
        UUID id,
        String name,
        String surname,
        String username,
        Role role,
        Instant createdAt
) {
}
