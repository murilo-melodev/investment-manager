package com.murilodev.investment_manager.controller;

import com.murilodev.investment_manager.dto.InvestmentRequest;
import com.murilodev.investment_manager.dto.InvestmentResponse;
import com.murilodev.investment_manager.mapper.InvestmentMapper;
import com.murilodev.investment_manager.model.Investment;
import com.murilodev.investment_manager.service.InvestmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/investments")
public class InvestmentController {

    private final InvestmentService investmentService;

    public InvestmentController(InvestmentService investmentService) {
        this.investmentService = investmentService;
    }

    @PostMapping
    public ResponseEntity<InvestmentResponse> createInvestment(@RequestBody @Valid InvestmentRequest investmentRequest) {
        Investment investment = investmentService.createInvestment(investmentRequest);
        return ResponseEntity.status(201).body(InvestmentMapper.toResponse(investment));
    }

    @GetMapping
    public List<InvestmentResponse> getInvestments() {
        return investmentService.listAllInvestments()
                .stream()
                .map(InvestmentMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public InvestmentResponse getInvestmentById(@PathVariable String id) {
       Investment investment = investmentService.getInvestmentById(id);
       return InvestmentMapper.toResponse(investment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvestmentById(@PathVariable String id) {
        investmentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
