package com.br.MarketCollector.finder.MarketPlace.Entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "marketplace")
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor
public class MarketPlace {

    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID marketId;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(length = 50, nullable = false, unique = true)
    private String code;

    @Column(name = "base_url", length = 200)
    private String baseUrl;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;


    @PrePersist 
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

}
