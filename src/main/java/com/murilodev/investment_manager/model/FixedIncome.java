package com.murilodev.investment_manager.model;

import com.murilodev.investment_manager.enums.AssetType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "fixed_incomes")
public class FixedIncome extends Asset {

    private LocalDate maturityDate;
    private Double interestRate;

    public FixedIncome() {}

    public FixedIncome(LocalDate maturityDate, Double interestRate, String name, Double price, AssetType type) {
        super(name, price, type);
        this.maturityDate = maturityDate;
        this.interestRate = interestRate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public Double getInterestRate() {
        return interestRate;
    }
}
