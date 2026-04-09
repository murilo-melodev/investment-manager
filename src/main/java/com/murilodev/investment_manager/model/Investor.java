package com.murilodev.investment_manager.model;

import com.murilodev.investment_manager.enums.RiskProfile;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "investors")
public class Investor {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private String email;
    private String cpf;
    private LocalDate birthDate;
    private LocalDateTime createdAt;
    @Enumerated(EnumType.STRING)
    private RiskProfile riskProfile;

    public Investor() {}

    public Investor (String name, String email, String cpf, LocalDate birthDate, RiskProfile riskProfile) {
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.riskProfile = riskProfile;
        this.createdAt = LocalDateTime.now();
        this.cpf = cpf;

    }

    public String getId() {
        return id;
    }

    public RiskProfile getRiskProfile() {
        return riskProfile;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public void setRiskProfile(RiskProfile riskProfile) {
        this.riskProfile = riskProfile;
    }
}
