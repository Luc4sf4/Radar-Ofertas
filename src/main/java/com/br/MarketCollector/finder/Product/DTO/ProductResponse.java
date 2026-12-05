package com.br.MarketCollector.finder.Product.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        String name,
        String description,
        String category,
        String imageUrl,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
}
