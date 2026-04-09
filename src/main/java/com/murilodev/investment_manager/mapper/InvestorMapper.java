package com.murilodev.investment_manager.mapper;

import com.murilodev.investment_manager.dto.InvestorRequest;
import com.murilodev.investment_manager.dto.InvestorResponse;
import com.murilodev.investment_manager.model.Investor;

public class InvestorMapper {

    public static InvestorResponse toResponse(Investor investor) {

    InvestorResponse investorResponse = new InvestorResponse(investor.getName(),
            investor.getEmail(), investor.getBirthDate(), investor.getRiskProfile(), investor.getId() );

    return investorResponse;

    }

    public static Investor toEntity(InvestorRequest request) {

       Investor investor = new Investor(request.getName(), request.getEmail(), request.getCpf(), request.getBirthDate(), request.getRiskProfile());
        return investor;

    }

}
