package com.murilodev.investment_manager.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "portfolios")
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    @ManyToOne
    private Investor investor;
    private LocalDateTime createdAt;

    public Portfolio() {}

    public Portfolio (String name, Investor investor) {
        this.name = name;
        this.investor = investor;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Investor getInvestor() {
        return investor;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


}
