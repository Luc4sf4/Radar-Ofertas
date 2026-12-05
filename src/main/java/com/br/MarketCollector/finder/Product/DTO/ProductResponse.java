package com.br.MarketCollector.finder.Product.DTO;

import java.time.LocalDateTime;

public record ProductResponse(
        Long id,
        String name,
        String description,
        String category,
        String imageUrl,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
}
