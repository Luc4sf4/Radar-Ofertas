package com.br.MarketCollector.finder.Product.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.br.MarketCollector.finder.Product.Entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
}
