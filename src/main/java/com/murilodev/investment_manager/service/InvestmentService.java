package com.murilodev.investment_manager.service;

import com.murilodev.investment_manager.dto.InvestmentRequest;
import com.murilodev.investment_manager.model.Asset;
import com.murilodev.investment_manager.model.Investment;
import com.murilodev.investment_manager.model.Portfolio;
import com.murilodev.investment_manager.repository.InvestmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InvestmentService {

    private final InvestmentRepository investmentRepository;
    private final PortfolioService portfolioService;
    private final AssetService assetService;

    public InvestmentService (InvestmentRepository investmentRepository, PortfolioService portfolioService,
                              AssetService assetService) {
        this.investmentRepository = investmentRepository;
        this.portfolioService = portfolioService;
        this.assetService = assetService;
    }

    public Investment createInvestment (InvestmentRequest investmentRequest) {

        Portfolio portfolio = portfolioService.getPortfolioById(investmentRequest.getPortfolioId());
        Asset asset = assetService.getAssetById(investmentRequest.getAssetId());

        if (investmentRequest.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        Investment investment = new Investment(portfolio, asset, investmentRequest.getAmount());
        return investmentRepository.save(investment);
    }

    public List<Investment> listAllInvestments () {
        return investmentRepository.findAll();
    }

    public Investment getInvestmentById (String id) {
        Optional<Investment> investment = investmentRepository.findById(id);
        if(investment.isEmpty()) {
            throw new IllegalArgumentException("Investment not found");
        }
        return investment.get();
    }

    public void deleteById (String id) {
        Optional<Investment> investment = investmentRepository.findById(id);
        if(investment.isEmpty()) {
            throw new IllegalArgumentException("Investment not found");
        }
        investmentRepository.deleteById(id);
    }


}
