package com.murilodev.investment_manager.dto;

import com.murilodev.investment_manager.enums.RiskProfile;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class InvestorRequest {

    @NotBlank(message = "name is required")
    private String name;

    @Email(message = "Email valid is required")
    private String email;

    @NotBlank(message = "Cpf is required")
    private String cpf;

    @NotNull(message = "BirthDate is required")
    private LocalDate birthDate;

    @NotNull(message = "RiskProfile is required")
    private RiskProfile riskProfile;

    public InvestorRequest() {}

    public InvestorRequest(String name, String email, String cpf, LocalDate birthDate, RiskProfile riskProfile) {
        this.name = name;
        this.email = email;
        this.cpf = cpf;
        this.birthDate = birthDate;
        this.riskProfile = riskProfile;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public RiskProfile getRiskProfile() {
        return riskProfile;
    }
}
