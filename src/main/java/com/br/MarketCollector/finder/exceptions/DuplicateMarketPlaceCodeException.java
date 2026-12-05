package com.br.MarketCollector.finder.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateMarketPlaceCodeException extends RuntimeException {

    public DuplicateMarketPlaceCodeException(String code) {
        super("Marketplace code already exists: " + code);
    }
}
