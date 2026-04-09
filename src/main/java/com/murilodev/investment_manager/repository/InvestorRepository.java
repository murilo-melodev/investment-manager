package com.murilodev.investment_manager.repository;

import com.murilodev.investment_manager.model.Investor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvestorRepository extends JpaRepository<Investor, String> {
}
