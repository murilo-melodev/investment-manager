package com.murilodev.investment_manager.controller;

import com.murilodev.investment_manager.dto.InvestorRequest;
import com.murilodev.investment_manager.dto.InvestorResponse;
import com.murilodev.investment_manager.enums.RiskProfile;
import com.murilodev.investment_manager.mapper.InvestorMapper;
import com.murilodev.investment_manager.model.Investor;
import com.murilodev.investment_manager.service.InvestorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/investors")
public class InvestorController {

    private final InvestorService investorService;

    public InvestorController(InvestorService investorService) {
        this.investorService = investorService;
    }

    @PostMapping
    public ResponseEntity<InvestorResponse> createInvestor(@RequestBody @Valid InvestorRequest request) {
        Investor investor = investorService.createInvestor(request);
        return ResponseEntity.status(201).body(InvestorMapper.toResponse(investor));
    }

    @GetMapping
    public List<InvestorResponse> listarInvestors() {
        return investorService.lisAllInvestor()
                .stream()
                .map(InvestorMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public InvestorResponse getInvestorById(@PathVariable String id) {
        Investor investor = investorService.getInvestorById(id);
        return InvestorMapper.toResponse(investor);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvestorById(@PathVariable String id) {
        investorService.deleteInvestorById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/riskProfile/{id}")
    public InvestorResponse updateRiskProfile(@PathVariable String id, @RequestBody RiskProfile riskProfile) {
       Investor investor = investorService.uptadeRiskProfile(id, riskProfile);
       return InvestorMapper.toResponse(investor);
    }

}
