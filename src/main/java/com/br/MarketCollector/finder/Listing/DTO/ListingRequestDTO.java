package com.br.MarketCollector.finder.Listing.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ListingRequestDTO(
        @NotNull Long productId,
        @NotNull Long marketplaceId,
        @NotBlank String externalId
) {
}
