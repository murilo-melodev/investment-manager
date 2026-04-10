
package com.murilodev.investment_manager.service;

import com.murilodev.investment_manager.dto.PortfolioRequest;
import com.murilodev.investment_manager.model.Investor;
import com.murilodev.investment_manager.model.Portfolio;
import com.murilodev.investment_manager.repository.PortfolioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final InvestorService investorService;

    public PortfolioService(PortfolioRepository portfolioRepository,
                            InvestorService investorService) {
        this.investorService = investorService;
        this.portfolioRepository = portfolioRepository;
    }

    public List<Portfolio> listAllPortfolios() {
        return portfolioRepository.findAll();
    }

    public Portfolio getPortfolioById(String id) {
        Optional<Portfolio> portfolio = portfolioRepository.findById(id);
        if (portfolio.isEmpty()) {
            throw new IllegalArgumentException("Portfoli not found");
        }
        return portfolio.get();
    }

    public Portfolio createPortfolio(PortfolioRequest portfolioRequest) {

        if (!portfolioRequest.getName().matches("[a-zA-ZÀ-ú ]+")) {
            throw new IllegalArgumentException("Name investor must start with a letter");
        }

        Investor investor = investorService.getInvestorById(portfolioRequest.getInvestorId());

        Portfolio portfolio = new Portfolio(portfolioRequest.getName(), investor);
        portfolioRepository.save(portfolio);
        return portfolio;
    }

    public void deletePortfolioById (String id) {
        Optional<Portfolio> portfolio = portfolioRepository.findById(id);
        if (portfolio.isEmpty()) {
            throw new IllegalArgumentException("Portfolio not found");
        }
        portfolioRepository.deleteById(id);
    }
}
