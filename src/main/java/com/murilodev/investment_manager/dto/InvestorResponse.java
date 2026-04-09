package com.murilodev.investment_manager.dto;

import com.murilodev.investment_manager.enums.RiskProfile;

import java.time.LocalDate;

public class InvestorResponse {

    private String name;
    private String email;
    private LocalDate birthDate;
    private RiskProfile riskProfile;
    private String id;

    public InvestorResponse () {}

    public InvestorResponse(String name, String email, LocalDate birthDate, RiskProfile riskProfile, String id) {
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.riskProfile = riskProfile;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public RiskProfile getRiskProfile() {
        return riskProfile;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getEmail() {
        return email;
    }

    public String getId() {
        return id;
    }
}
