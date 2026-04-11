package com.murilodev.investment_manager.controller;

import com.murilodev.investment_manager.dto.AssetRequest;
import com.murilodev.investment_manager.dto.AssetResponse;
import com.murilodev.investment_manager.mapper.AssetMapper;
import com.murilodev.investment_manager.model.Asset;
import com.murilodev.investment_manager.service.AssetService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/assets")
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @PostMapping
    public ResponseEntity<AssetResponse> addAsset(@RequestBody @Valid AssetRequest assetRequest) {
        Asset asset = assetService.createAsset(assetRequest);
        return ResponseEntity.status(201).body(AssetMapper.toResponse(asset));
    }

    @GetMapping
    public List<AssetResponse> listAllAssets() {
        return assetService.listAllAssets()
                .stream()
                .map(AssetMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public AssetResponse getAssetById(@PathVariable String id) {
        Asset asset = assetService.getAssetById(id);
        return AssetMapper.toResponse(asset);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>  deleteAssetById(@PathVariable String id) {
        assetService.deleteAssetById(id);
        return ResponseEntity.noContent().build();
    }




}
