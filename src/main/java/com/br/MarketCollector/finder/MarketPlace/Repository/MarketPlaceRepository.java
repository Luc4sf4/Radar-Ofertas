package com.br.MarketCollector.finder.MarketPlace.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.br.MarketCollector.finder.MarketPlace.Entity.MarketPlace;

@Repository 
public interface MarketPlaceRepository extends JpaRepository<MarketPlace, UUID> {
    Optional<MarketPlace> findByCode(String code);

    boolean existsByCode(String code);

}
