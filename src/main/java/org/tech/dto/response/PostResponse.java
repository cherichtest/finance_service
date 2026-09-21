package org.tech.dto.response;

import org.tech.entity.UserApp;
import org.tech.entity.enums.Category;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PostResponse(
        UUID id,
        String title,
        BigDecimal price,
        Category category,
        UserApp user,
        Instant createdAt
) {
}
