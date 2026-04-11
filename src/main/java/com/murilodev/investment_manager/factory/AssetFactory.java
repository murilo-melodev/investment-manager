package com.murilodev.investment_manager.factory;

import com.murilodev.investment_manager.enums.AssetType;
import com.murilodev.investment_manager.model.Asset;
import com.murilodev.investment_manager.model.Crypto;
import com.murilodev.investment_manager.model.FixedIncome;
import com.murilodev.investment_manager.model.Stock;

import java.time.LocalDate;

public class AssetFactory {

    public static Asset create(AssetType type, String name, Double price,
                               String ticker, String exchange, LocalDate maturityDate,
                               Double interestRate, String symbol, String network) {

        return switch (type) {
            case STOCK -> new Stock(ticker, exchange, name, price, type);
            case FIXED_INCOME -> new FixedIncome(maturityDate, interestRate, name, price, type);
            case CRYPTO -> new Crypto(symbol, network, name, price, type);
        };

    }
}
