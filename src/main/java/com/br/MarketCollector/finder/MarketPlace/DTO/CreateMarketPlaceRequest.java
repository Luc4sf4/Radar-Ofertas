package com.br.MarketCollector.finder.MarketPlace.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Define os campos que o cliente pode enviar ao cadastrar um marketplace.
 * Identificador, status e data de criação permanecem sob controle do servidor.
 */
public record CreateMarketPlaceRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Size(max = 50) String code,
        @Size(max = 200) String baseUrl) {
}
