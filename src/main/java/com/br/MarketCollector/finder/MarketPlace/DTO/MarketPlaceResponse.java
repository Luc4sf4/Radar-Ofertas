package com.br.MarketCollector.finder.MarketPlace.DTO;

import java.time.LocalDateTime;

/**
 * Dados do marketplace devolvidos pela API após a criação.
 */
public record MarketPlaceResponse(
        Long marketPlaceId,
        String name,
        String code,
        String baseUrl,
        Boolean active,
        LocalDateTime createdAt) {
}
