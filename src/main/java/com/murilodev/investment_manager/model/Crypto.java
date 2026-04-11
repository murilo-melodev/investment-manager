package com.murilodev.investment_manager.model;

import com.murilodev.investment_manager.enums.AssetType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "cryptos")
public class Crypto extends Asset{

    private String symbol;
    private String network;

    public Crypto() {}

    public Crypto(String symbol, String network, String name, Double price, AssetType type) {
        super(name, price, type);
        this.symbol = symbol;
        this.network = network;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getNetwork() {
        return network;
    }
}
