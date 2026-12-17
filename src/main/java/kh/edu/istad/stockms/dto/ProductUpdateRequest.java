package kh.edu.istad.stockms.dto;

import java.math.BigDecimal;

public record ProductUpdateRequest(
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        Boolean isAvailable,
        Integer categoryId
) {
}
