package com.br.MarketCollector.finder.MarketPlace.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Dados do marketplace devolvidos pela API após a criação.
 */
public record MarketPlaceResponse(
        UUID id,
        String name,
        String code,
        String baseUrl,
        Boolean active,
        LocalDateTime createdAt) {
}
