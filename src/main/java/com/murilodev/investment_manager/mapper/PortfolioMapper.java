package com.murilodev.investment_manager.mapper;

import com.murilodev.investment_manager.dto.PortfolioResponse;
import com.murilodev.investment_manager.model.Portfolio;

public class PortfolioMapper {

    public static PortfolioResponse toResponse(Portfolio portfolio) {

        PortfolioResponse response = new PortfolioResponse(portfolio.getId(), portfolio.getName(),
                portfolio.getInvestor().getId(), portfolio.getCreatedAt());
        return response;
    }
}
