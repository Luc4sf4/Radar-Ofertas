package com.br.MarketCollector.finder.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MarketplaceNotFoundException extends RuntimeException {

    public MarketplaceNotFoundException(Long id) {
        super("Marketplace not found: " + id);
    }
}
