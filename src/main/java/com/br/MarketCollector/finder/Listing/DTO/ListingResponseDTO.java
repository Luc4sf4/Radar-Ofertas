package com.br.MarketCollector.finder.Listing.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

public record ListingResponseDTO(
        UUID listingId,
        String externalId,
        Boolean active,
        UUID productId,
        UUID marketplaceId,
        LocalDateTime createdAt
) {
}
