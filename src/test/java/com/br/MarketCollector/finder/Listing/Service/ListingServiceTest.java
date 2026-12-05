package com.br.MarketCollector.finder.Listing.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.br.MarketCollector.finder.Listing.DTO.ListingRequestDTO;
import com.br.MarketCollector.finder.Listing.DTO.ListingResponseDTO;
import com.br.MarketCollector.finder.Listing.Entity.Listing;
import com.br.MarketCollector.finder.Listing.Repository.ListingRepository;
import com.br.MarketCollector.finder.MarketPlace.Entity.MarketPlace;
import com.br.MarketCollector.finder.MarketPlace.Repository.MarketPlaceRepository;
import com.br.MarketCollector.finder.Product.Entity.Product;
import com.br.MarketCollector.finder.Product.Repository.ProductRepository;
import com.br.MarketCollector.finder.exceptions.DuplicateListingException;

@ExtendWith(MockitoExtension.class)
class ListingServiceTest {

    @Mock
    private ListingRepository listingRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private MarketPlaceRepository marketPlaceRepository;

    private ListingService listingService;

    @BeforeEach
    void setUp() {
        listingService = new ListingService(
                listingRepository,
                productRepository,
                marketPlaceRepository);
    }

    @Test
    void createSavesListingAndReturnsResponse() {
        ListingRequestDTO request = new ListingRequestDTO(10L, 20L, "SKU-123");
        Product product = new Product();
        product.setId(10L);
        MarketPlace marketplace = new MarketPlace();
        marketplace.setMarketId(20L);
        UUID listingId = UUID.randomUUID();

        when(productRepository.findById(10L)).thenReturn(Optional.of(product));
        when(marketPlaceRepository.findById(20L)).thenReturn(Optional.of(marketplace));
        when(listingRepository.existsByMarketPlace_MarketIdAndExternalId(20L, "SKU-123"))
                .thenReturn(false);
        when(listingRepository.save(any(Listing.class))).thenAnswer(invocation -> {
            Listing saved = invocation.getArgument(0);
            saved.setListingId(listingId);
            return saved;
        });

        ListingResponseDTO response = listingService.create(request);

        assertEquals(listingId, response.listingId());
        assertEquals("SKU-123", response.externalId());
        assertEquals(10L, response.productId());
        assertEquals(20L, response.marketplaceId());
        verify(listingRepository).save(any(Listing.class));
    }

    @Test
    void createRejectsDuplicateMarketplaceExternalId() {
        ListingRequestDTO request = new ListingRequestDTO(10L, 20L, "SKU-123");
        Product product = new Product();
        MarketPlace marketplace = new MarketPlace();
        marketplace.setMarketId(20L);

        when(productRepository.findById(10L)).thenReturn(Optional.of(product));
        when(marketPlaceRepository.findById(20L)).thenReturn(Optional.of(marketplace));
        when(listingRepository.existsByMarketPlace_MarketIdAndExternalId(20L, "SKU-123"))
                .thenReturn(true);

        assertThrows(DuplicateListingException.class, () -> listingService.create(request));
    }
}
