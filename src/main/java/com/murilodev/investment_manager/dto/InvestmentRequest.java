package com.murilodev.investment_manager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InvestmentRequest {

    @NotBlank(message = "portfolioId is required")
    private String portfolioId;

    @NotBlank(message = "assetId is required")
    private String assetId;

    @NotNull(message = "amount is required")
    private Double amount;

    public InvestmentRequest() {}

    public InvestmentRequest(String portfolioId, String assetId, Double amount) {
        this.portfolioId = portfolioId;
        this.assetId = assetId;
        this.amount = amount;
    }

    public String getPortfolioId() {
        return portfolioId;
    }

    public Double getAmount() {
        return amount;
    }

    public String getAssetId() {
        return assetId;
    }
}
