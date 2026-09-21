package org.tech.dto.request;

public record CreateUserAppRequest(
        String name,
        String surname,
        String username,
        String password
) {
}