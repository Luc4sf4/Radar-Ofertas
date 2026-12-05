package com.br.MarketCollector.finder.Listing.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.MarketCollector.finder.Listing.DTO.ListingResponseDTO;
import com.br.MarketCollector.finder.Listing.Service.ListingService;
import com.br.MarketCollector.finder.Product.Entity.Product;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("api/listings")
public class ListingController {

    @Autowired 
    private ListingService listingService;

    @GetMapping()
    public List<ListingResponseDTO> findAll() {
        return listingService.getAllListings();
    }
    
    @GetMapping("/product/{productId}")
    public List<ListingResponseDTO> getByProductId(@PathVariable UUID productId) {
        return listingService.findByProduct(productId);
    }

    @GetMapping("/market/{marketId}")
    public List<ListingResponseDTO> getByMarketId(@PathVariable UUID marketId) {
        return listingService.findByMarketplace(marketId);
    }
        

}
