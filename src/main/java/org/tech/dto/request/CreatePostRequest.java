package org.tech.dto.request;

import org.tech.entity.enums.Category;

import java.math.BigDecimal;

public record CreatePostRequest(
        String title,
        BigDecimal price,
        Category category
) {
}