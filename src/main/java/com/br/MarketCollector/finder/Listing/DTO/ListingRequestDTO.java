package com.br.MarketCollector.finder.Listing.DTO;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ListingRequestDTO(
        @NotNull UUID productId,
        @NotNull UUID marketplaceId,
        @NotBlank String externalId
) {
}
