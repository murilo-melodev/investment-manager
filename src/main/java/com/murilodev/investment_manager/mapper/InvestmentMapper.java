package com.murilodev.investment_manager.mapper;

import com.murilodev.investment_manager.dto.InvestmentResponse;
import com.murilodev.investment_manager.model.Investment;

public class InvestmentMapper {

    public static InvestmentResponse toResponse (Investment investment) {

        return new InvestmentResponse(investment.getId(), investment.getPortfolio().getId(), investment.getAsset().getId(), investment.getAsset().getName(),
                investment.getAmount(), investment.getCreatedAt());

    }
}

