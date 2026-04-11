package com.murilodev.investment_manager.dto;

import com.murilodev.investment_manager.enums.AssetType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AssetResponse {

    private String id;
    private String name;
    private Double price;
    private LocalDateTime createdAt;
    private AssetType type;
    private String ticker;
    private String exchange;
    private LocalDate maturityDate;
    private Double interestRate;
    private  String symbol;
    private  String network;

    public AssetResponse() {}

    public AssetResponse(String id, String name, Double price, LocalDateTime createdAt, AssetType type,
                         String ticker, String exchange, LocalDate maturityDate, Double interestRate, String symbol, String network) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.createdAt = createdAt;
        this.type = type;
        this.ticker = ticker;
        this.exchange = exchange;
        this.maturityDate = maturityDate;
        this.interestRate = interestRate;
        this.symbol = symbol;
        this.network = network;

    }

    public String getId() {
        return id;
    }

    public String getNetwork() {
        return network;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public String getExchange() {
        return exchange;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getName() {
        return name;
    }

    public AssetType getType() {
        return type;
    }

    public Double getPrice() {
        return price;
    }

    public String getTicker() {
        return ticker;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public String getSymbol() {
        return symbol;
    }
}
