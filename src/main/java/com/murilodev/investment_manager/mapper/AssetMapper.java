package com.murilodev.investment_manager.mapper;

import com.murilodev.investment_manager.dto.AssetResponse;
import com.murilodev.investment_manager.model.Asset;
import com.murilodev.investment_manager.model.Crypto;
import com.murilodev.investment_manager.model.FixedIncome;
import com.murilodev.investment_manager.model.Stock;

public class AssetMapper {

    public static AssetResponse toResponse (Asset asset) {

        if(asset instanceof Stock stock) {
            return new AssetResponse(asset.getId(), asset.getName(), asset.getPrice(), asset.getCreatedAt(),
                    asset.getType(), stock.getTicker(), stock.getExchange(), null, null, null, null);
        }

        if (asset instanceof FixedIncome fixedIncome) {
            return new AssetResponse(asset.getId(), asset.getName(), asset.getPrice(), asset.getCreatedAt(), asset.getType(), null, null,
                    fixedIncome.getMaturityDate(), fixedIncome.getInterestRate(), null, null);
        }

        if (asset instanceof Crypto  crypto) {
           return new AssetResponse(crypto.getId(), crypto.getName(), crypto.getPrice(), crypto.getCreatedAt(),
                   asset.getType(), null, null, null, null, crypto.getSymbol(), crypto.getNetwork());
        }
        throw new IllegalArgumentException("Unknown Asset Type");
    }
}
