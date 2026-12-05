package com.br.MarketCollector.finder.MarketPlace.Service;

import org.springframework.stereotype.Service;

import com.br.MarketCollector.finder.MarketPlace.DTO.CreateMarketPlaceRequest;
import com.br.MarketCollector.finder.MarketPlace.DTO.MarketPlaceResponse;
import com.br.MarketCollector.finder.MarketPlace.Entity.MarketPlace;
import com.br.MarketCollector.finder.MarketPlace.Repository.MarketPlaceRepository;
import com.br.MarketCollector.finder.exceptions.DuplicateMarketPlaceCodeException;

@Service
public class MarketPlaceService {

    private final MarketPlaceRepository marketPlaceRepository;

    public MarketPlaceService(MarketPlaceRepository marketPlaceRepository) {
        this.marketPlaceRepository = marketPlaceRepository;
    }

    public MarketPlaceResponse saveMarketPlace(CreateMarketPlaceRequest request) {
        // Mantém o código único e permite responder 409 quando já estiver cadastrado.
        if (marketPlaceRepository.existsByCode(request.code())) {
            throw new DuplicateMarketPlaceCodeException(request.code());
        }

        // Converte o DTO validado em entidade; campos internos ficam sob controle da aplicação.
        MarketPlace savedMarketPlace = marketPlaceRepository.save(convertToEntity(request));
        return convertToDTO(savedMarketPlace);
    }

    public MarketPlace convertToEntity(CreateMarketPlaceRequest request) {
        MarketPlace marketPlace = new MarketPlace();
        marketPlace.setName(request.name());
        marketPlace.setCode(request.code());
        marketPlace.setBaseUrl(request.baseUrl());
        return marketPlace;
    }

    public MarketPlaceResponse convertToDTO(MarketPlace marketPlace) {
        return new MarketPlaceResponse(
                marketPlace.getMarketId(),
                marketPlace.getName(),
                marketPlace.getCode(),
                marketPlace.getBaseUrl(),
                marketPlace.getActive(),
                marketPlace.getCreatedAt()
        );
    }
}
