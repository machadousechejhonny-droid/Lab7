package com.graphql.Lab7.controller;

import com.graphql.Lab7.entity.Credit;
import com.graphql.Lab7.entity.CreditCategory;
import com.graphql.Lab7.service.CreditService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class CreditController {

	private final CreditService creditService;

	public CreditController(CreditService creditService) {
		this.creditService = creditService;
	}

	@QueryMapping
	public Credit creditById(@Argument Long id) {
		return creditService.getCreditById(id);
	}

	@QueryMapping
	public List<Credit> creditsByCategory(@Argument CreditCategory category) {
		return creditService.getCreditsByCategory(category);
	}

	@QueryMapping
	public List<Credit> allCredits() {
		return creditService.getAllCredits();
	}

	@MutationMapping
	public Credit grantCredit(@Argument Long clientId, @Argument CreditCategory category,
			@Argument double amount, @Argument double interestRate, @Argument int termMonths) {
		return creditService.grantCredit(clientId, category, BigDecimal.valueOf(amount),
				BigDecimal.valueOf(interestRate), termMonths);
	}

	@SchemaMapping(typeName = "Credit", field = "grantedAt")
	public String grantedAt(Credit credit) {
		return credit.getGrantedAt().toString();
	}

	@SchemaMapping(typeName = "Credit", field = "amount")
	public double amount(Credit credit) {
		return credit.getAmount().doubleValue();
	}

	@SchemaMapping(typeName = "Credit", field = "interestRate")
	public double interestRate(Credit credit) {
		return credit.getInterestRate().doubleValue();
	}
}
