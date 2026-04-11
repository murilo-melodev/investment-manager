package com.murilodev.investment_manager.model;

import com.murilodev.investment_manager.enums.AssetType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "stocks")
public class Stock extends Asset{

    private String ticker;
    private String exchange;

    public Stock() {}

    public Stock(String ticket, String exchange, String name, Double price, AssetType type) {
        super(name, price, type);
        this.ticker = ticket;
        this.exchange = exchange;
    }

    public String getTicker() {
        return ticker;
    }

    public String getExchange() {
        return exchange;
    }
}