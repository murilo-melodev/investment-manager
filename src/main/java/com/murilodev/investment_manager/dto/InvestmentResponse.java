package com.murilodev.investment_manager.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class InvestmentResponse {

    private String id;
    private String portfolioId;
    private String assetId;
    private String assetName;
    private Double amount;
    private LocalDateTime investedAt;

    public InvestmentResponse() {}

    public InvestmentResponse(String id, String portfolioId, String assetId, String assetName, Double amount,  LocalDateTime investedAt) {
        this.id = id;
        this.portfolioId = portfolioId;
        this.assetId = assetId;
        this.assetName = assetName;
        this.amount = amount;
        this.investedAt = investedAt;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getInvestedAt() {
        return investedAt;
    }

    public Double getAmount() {
        return amount;
    }

    public String getAssetName() {
        return assetName;
    }

    public String getAssetId() {
        return assetId;
    }

    public String getPortfolioId() {
        return portfolioId;
    }
}
