package com.murilodev.investment_manager.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "investments")
public class Investment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @ManyToOne
    private Portfolio portfolio;
    @ManyToOne
    private Asset asset;
    private Double amount;
    private LocalDateTime createdAt;

    public Investment() {}

    public Investment(Portfolio portfolio, Asset asset, Double amount) {
        this.portfolio = portfolio;
        this.asset = asset;
        this.amount = amount;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public Asset getAsset() {
        return asset;
    }

    public Double getAmount() {
        return amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
