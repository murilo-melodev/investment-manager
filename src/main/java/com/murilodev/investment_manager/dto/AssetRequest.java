package com.murilodev.investment_manager.dto;

import com.murilodev.investment_manager.enums.AssetType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class AssetRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotNull(message = "price is required")
    private Double price;

    @NotNull(message = "type is required")
    private AssetType type;
    private String ticker;
    private String exchange;
    private LocalDate maturityDate;
    private Double interestRate;
    private String symbol;
    private String network;

    public AssetRequest() {}

    public AssetRequest (String name, Double price, AssetType type, LocalDate maturityDate, String ticker,
                         String exchange, String symbol, String network,  Double interestRate) {
        this.name = name;
        this.price = price;
        this.type = type;
        this.maturityDate = maturityDate;
        this.ticker = ticker;
        this.exchange = exchange;
        this.symbol = symbol;
        this.network = network;
        this.interestRate = interestRate;
    }

    public String getName() {
        return name;
    }

    public String getNetwork() {
        return network;
    }

    public String getSymbol() {
        return symbol;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public String getExchange() {
        return exchange;
    }

    public String getTicker() {
        return ticker;
    }

    public AssetType getType() {
        return type;
    }

    public Double getPrice() {
        return price;
    }
}
