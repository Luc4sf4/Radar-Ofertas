package com.br.MarketCollector.finder.Product.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateProductRequest(
        @NotBlank @Size(max = 255) String name,
        String description,
        @Size(max = 255) String category,
        String imageUrl) {
}
