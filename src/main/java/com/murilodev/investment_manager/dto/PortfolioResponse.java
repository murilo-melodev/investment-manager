package com.murilodev.investment_manager.dto;

import java.time.LocalDateTime;

public class PortfolioResponse {

    private String id;
    private String name;
    private String investorId;
    private LocalDateTime createdAt;

    public PortfolioResponse() {}

    public PortfolioResponse(String id, String name, String investorId, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.investorId = investorId;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getInvestorId() {
        return investorId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getName() {
        return name;
    }
}
