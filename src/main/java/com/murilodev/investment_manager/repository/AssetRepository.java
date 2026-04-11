package com.murilodev.investment_manager.repository;

import com.murilodev.investment_manager.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset, String> {
}
