package com.murilodev.investment_manager.service;

import com.murilodev.investment_manager.dto.AssetRequest;
import com.murilodev.investment_manager.enums.AssetType;
import com.murilodev.investment_manager.factory.AssetFactory;
import com.murilodev.investment_manager.model.Asset;
import com.murilodev.investment_manager.repository.AssetRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class AssetService {

    private final AssetRepository assetRepository;

    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public Asset createAsset(AssetRequest assetRequest) {

        if (assetRequest.getType() == AssetType.STOCK) {

            if (assetRequest.getTicker() == null || assetRequest.getTicker().isBlank()) {
                throw new IllegalArgumentException("Ticker is required for STOCK");
            }

            if (assetRequest.getExchange() == null || assetRequest.getExchange().isBlank()) {
                throw new IllegalArgumentException("Exchange is required for STOCK");
            }
        }

        if (assetRequest.getType() == AssetType.FIXED_INCOME) {
            if (assetRequest.getMaturityDate() == null) {
                throw new IllegalArgumentException("MaturityDate is required for FIXED_INCOME");
            }

            if (assetRequest.getInterestRate() == null) {
                throw new IllegalArgumentException("Interest is required for FIXED_INCOME");
            }

        }

        if (assetRequest.getType() == AssetType.CRYPTO) {
            if (assetRequest.getSymbol() == null || assetRequest.getSymbol().isBlank()) {
                throw new IllegalArgumentException("Symbol is required for CRYPTO");
            }

            if (assetRequest.getNetwork() == null || assetRequest.getNetwork().isBlank()) {
                throw new IllegalArgumentException("Network is required for CRYPTO");
            }
        }

        Asset asset = AssetFactory.create(assetRequest.getType(), assetRequest.getName(), assetRequest.getPrice(), assetRequest.getTicker(), assetRequest.getExchange(),
                assetRequest.getMaturityDate(),assetRequest.getInterestRate(), assetRequest.getSymbol(), assetRequest.getNetwork());

        assetRepository.save(asset);
        return asset;

    }

    public List<Asset> listAllAssets() {
        return assetRepository.findAll();
    }

    public Asset getAssetById(String id) {
        Optional<Asset> asset = assetRepository.findById(id);
        if(asset.isEmpty()) {
            throw new IllegalArgumentException("Asset not found");
        }
        return asset.get();
    }

    public void deleteAssetById(String id) {
        Optional<Asset> asset = assetRepository.findById(id);
        if(asset.isEmpty()) {
            throw new IllegalArgumentException("Asset not found");
        }
        assetRepository.deleteById(id);
    }


}
