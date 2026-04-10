package com.murilodev.investment_manager.dto;

import jakarta.validation.constraints.NotBlank;

public class PortfolioRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "investorId is required")
    private String investorId;

    public PortfolioRequest() {}

    public PortfolioRequest(String name, String investorId) {
        this.name = name;
        this.investorId = investorId;
    }

    public String getName() {
        return name;
    }

    public String getInvestorId() {
        return investorId;
    }


}
