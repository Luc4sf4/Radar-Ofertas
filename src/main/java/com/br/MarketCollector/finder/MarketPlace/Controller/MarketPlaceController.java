package com.br.MarketCollector.finder.MarketPlace.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.MarketCollector.finder.MarketPlace.DTO.CreateMarketPlaceRequest;
import com.br.MarketCollector.finder.MarketPlace.DTO.MarketPlaceResponse;
import com.br.MarketCollector.finder.MarketPlace.Service.MarketPlaceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/marketplace")
public class MarketPlaceController {

    private final MarketPlaceService marketPlaceService;

    public MarketPlaceController(MarketPlaceService marketPlaceService) {
        this.marketPlaceService = marketPlaceService;
    }

    @PostMapping
    public ResponseEntity<MarketPlaceResponse> saveMarketPlace(
            @Valid @RequestBody CreateMarketPlaceRequest request) {
        MarketPlaceResponse response = marketPlaceService.saveMarketPlace(request);
        // Retorna 201 junto com o DTO, sem expor diretamente a entidade JPA.
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
