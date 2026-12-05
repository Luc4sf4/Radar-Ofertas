package com.br.MarketCollector.finder.Listing.Repository;

import java.util.UUID;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.br.MarketCollector.finder.Listing.Entity.Listing;


@Repository 
public interface ListingRepository extends JpaRepository<Listing, UUID> {
    boolean existsByMarketPlace_MarketIdAndExternalId(Long marketId, String externalId);

    List<Listing> findByProduct_Id(Long productId);

    List<Listing> findByMarketPlace_MarketId(Long marketplaceId);
}
