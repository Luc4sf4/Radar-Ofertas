package com.br.MarketCollector.finder.Listing.Service;

import org.springframework.stereotype.Service;

import com.br.MarketCollector.finder.Listing.DTO.ListingRequestDTO;
import com.br.MarketCollector.finder.Listing.DTO.ListingResponseDTO;
import com.br.MarketCollector.finder.Listing.Entity.Listing;
import com.br.MarketCollector.finder.Listing.Repository.ListingRepository;
import com.br.MarketCollector.finder.MarketPlace.Entity.MarketPlace;
import com.br.MarketCollector.finder.MarketPlace.Repository.MarketPlaceRepository;
import com.br.MarketCollector.finder.Product.Entity.Product;
import com.br.MarketCollector.finder.Product.Repository.ProductRepository;
import com.br.MarketCollector.finder.exceptions.DuplicateListingException;
import com.br.MarketCollector.finder.exceptions.MarketplaceNotFoundException;
import com.br.MarketCollector.finder.exceptions.ProductNotFoundException;

import java.util.List;

@Service 
public class ListingService {

    private final ListingRepository listingRepository;
    private final ProductRepository productRepository;
    private final MarketPlaceRepository marketPlaceRepository;

    public ListingService(
            ListingRepository listingRepository,
            ProductRepository productRepository,
            MarketPlaceRepository marketPlaceRepository) {
        this.listingRepository = listingRepository;
        this.productRepository = productRepository;
        this.marketPlaceRepository = marketPlaceRepository;
    }

    public List<ListingResponseDTO> getAllListings() {
        List<Listing> listings = listingRepository.findAll();
        return listings.stream()
                .map(this::convertToDto)
                .toList();
    }

    public List<ListingResponseDTO> findByProduct(Long productId) {
        return listingRepository.findByProduct_Id(productId)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public List<ListingResponseDTO> findByMarketplace(Long marketplaceId) {
        return listingRepository.findByMarketPlace_MarketId(marketplaceId)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public ListingResponseDTO create(ListingRequestDTO request) {
        Listing listing = convertToEntity(request);
        Long marketplaceId = listing.getMarketPlace().getMarketId();

        if (listingRepository.existsByMarketPlace_MarketIdAndExternalId(
                marketplaceId, listing.getExternalId())) {
            throw new DuplicateListingException(marketplaceId, listing.getExternalId());
        }

        return convertToDto(listingRepository.save(listing));
    }

    public Listing convertToEntity(ListingRequestDTO request) {
        Product product = productRepository.findById(request.productId())
            .orElseThrow(() -> new ProductNotFoundException(request.productId()));

    MarketPlace marketPlace = marketPlaceRepository.findById(request.marketplaceId())
            .orElseThrow(() ->
                    new MarketplaceNotFoundException(request.marketplaceId()));

    Listing listing = new Listing();
    listing.setProduct(product);
    listing.setMarketPlace(marketPlace);
    listing.setExternalId(request.externalId());

    return listing;
    }

    public ListingResponseDTO convertToDto(Listing listing) {
        return new ListingResponseDTO(
               listing.getListingId(),
               listing.getExternalId(),
                listing.getActive(),
                listing.getProduct().getId(),
                listing.getMarketPlace().getMarketId(),
                listing.getCreatedAt()
        );
    }

}
