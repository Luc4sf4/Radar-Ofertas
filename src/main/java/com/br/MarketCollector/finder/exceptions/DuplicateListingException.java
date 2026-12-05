package com.br.MarketCollector.finder.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateListingException extends RuntimeException {

    public DuplicateListingException(Long marketplaceId, String externalId) {
        super("Listing already exists for marketplace " + marketplaceId + ": " + externalId);
    }
}
