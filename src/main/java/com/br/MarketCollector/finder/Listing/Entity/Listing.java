package com.br.MarketCollector.finder.Listing.Entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.br.MarketCollector.finder.MarketPlace.Entity.MarketPlace;
import com.br.MarketCollector.finder.Product.Entity.Product;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(
    name = "listings",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_listing_marketplace_external_id",
            columnNames = {"marketplace_id", "external_id"}
        )
    }
)
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class Listing {

    @Id
    @Column (name = "listing_id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID listingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marketplace_id", nullable = false)
    private MarketPlace marketPlace;

    @Column(name = "external_id", nullable = false)
    private String externalId;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;


    @PrePersist 
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.active == null) {
            this.active = true;
        }
    }

}
