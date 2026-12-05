package com.br.MarketCollector.finder.Listing.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.MarketCollector.finder.Listing.DTO.ListingRequestDTO;
import com.br.MarketCollector.finder.Listing.DTO.ListingResponseDTO;
import com.br.MarketCollector.finder.Listing.Service.ListingService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/listings")
public class ListingController {

    private final ListingService listingService;

    public ListingController(ListingService listingService) {
        this.listingService = listingService;
    }

    @PostMapping
    public ResponseEntity<ListingResponseDTO> create(
            @Valid @RequestBody ListingRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(listingService.create(request));
    }

    @GetMapping()
    public List<ListingResponseDTO> findAll() {
        return listingService.getAllListings();
    }
    
    @GetMapping("/product/{productId}")
    public List<ListingResponseDTO> getByProductId(@PathVariable Long productId) {
        return listingService.findByProduct(productId);
    }

    @GetMapping("/market/{marketId}")
    public List<ListingResponseDTO> getByMarketId(@PathVariable Long marketId) {
        return listingService.findByMarketplace(marketId);
    }
        

}
