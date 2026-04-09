package com.murilodev.investment_manager.service;

import com.murilodev.investment_manager.dto.InvestorRequest;
import com.murilodev.investment_manager.enums.RiskProfile;
import com.murilodev.investment_manager.model.Investor;
import com.murilodev.investment_manager.repository.InvestorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class InvestorService {

    private final InvestorRepository investorRepository;

    public InvestorService(InvestorRepository investorRepository) {
        this.investorRepository = investorRepository;
    }

    public Investor createInvestor(InvestorRequest investorRequest) {

        if(investorRequest.getCpf().length() != 11 ) {
            throw new IllegalArgumentException("Cpf investor must be 11 digits long");
        }

        if(ChronoUnit.YEARS.between(investorRequest.getBirthDate(), LocalDate.now()) < 18){
            throw new IllegalArgumentException("Birth date Over 18 years old");
        }

        if(!investorRequest.getName().matches("[a-zA-ZÀ-ú ]+")) {
            throw new IllegalArgumentException("Name investor must start with a letter");
        }

        Investor investor = new Investor(investorRequest.getName(), investorRequest.getEmail(), investorRequest.getCpf(),
                investorRequest.getBirthDate(), investorRequest.getRiskProfile());
        investorRepository.save(investor);
        return investor;

    }

    public List<Investor> lisAllInvestor() {
        return investorRepository.findAll();
    }

    public Investor getInvestorById(String id) {
        Optional<Investor> investor = investorRepository.findById(id);
        if(investor.isEmpty()) {
            throw new IllegalArgumentException("Investor not found");
        }
        return investor.get();
    }

    public Investor uptadeRiskProfile(String id, RiskProfile riskProfile) {
        Optional<Investor> investor = investorRepository.findById(id);
        if(investor.isEmpty()) {
            throw new IllegalArgumentException("Investor not found");
        }

        Investor foundInvestor = investor.get();
        foundInvestor.setRiskProfile(riskProfile);
        investorRepository.save(foundInvestor);
        return foundInvestor;
    }

    public void deleteInvestorById(String id) {
        Optional<Investor> investor = investorRepository.findById(id);
        if(investor.isEmpty()) {
            throw new IllegalArgumentException("Investor not found");
        }
        investorRepository.deleteById(id);
    }





}
