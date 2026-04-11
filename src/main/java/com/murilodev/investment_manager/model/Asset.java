package com.murilodev.investment_manager.model;

import com.murilodev.investment_manager.enums.AssetType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "assets")
@Inheritance(strategy = InheritanceType.JOINED )
public abstract class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private Double price;
    private LocalDateTime createdAt;
    @Enumerated(EnumType.STRING)
    private AssetType type;

    public Asset() {}

    public Asset(String name, Double price, AssetType type) {
        this.name = name;
        this.price = price;
        this.type = type;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public AssetType getType() {
        return type;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }


}


