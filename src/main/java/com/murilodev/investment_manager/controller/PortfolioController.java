package com.murilodev.investment_manager.controller;


import com.murilodev.investment_manager.dto.PortfolioRequest;
import com.murilodev.investment_manager.dto.PortfolioResponse;
import com.murilodev.investment_manager.mapper.PortfolioMapper;
import com.murilodev.investment_manager.model.Portfolio;
import com.murilodev.investment_manager.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/v1/portfolios")
public class PortfolioController {

    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @PostMapping
    public ResponseEntity<PortfolioResponse> createPortfolio(@RequestBody @Valid PortfolioRequest request) {
        Portfolio portfolio = portfolioService.createPortfolio(request);
        return ResponseEntity.status(201).body(PortfolioMapper.toResponse(portfolio));
    }

    @GetMapping
    public List<PortfolioResponse> listarPortfolios() {
      return portfolioService.listAllPortfolios()
                .stream()
                .map(PortfolioMapper:: toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public PortfolioResponse getPortfolioById(@PathVariable String id) {
        Portfolio portfolio = portfolioService.getPortfolioById(id);
        return PortfolioMapper.toResponse(portfolio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePortfolioById(@PathVariable String id) {
        portfolioService.deletePortfolioById(id);
        return ResponseEntity.noContent().build();
    }

}
