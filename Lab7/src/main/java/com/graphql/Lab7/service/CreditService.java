package com.graphql.Lab7.service;

import com.graphql.Lab7.entity.*;
import com.graphql.Lab7.repository.ClientRepository;
import com.graphql.Lab7.repository.CreditRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CreditService {

	private final CreditRepository creditRepository;
	private final ClientRepository clientRepository;

	public CreditService(CreditRepository creditRepository, ClientRepository clientRepository) {
		this.creditRepository = creditRepository;
		this.clientRepository = clientRepository;
	}

	public Credit grantCredit(Long clientId, CreditCategory category, BigDecimal amount,
			BigDecimal interestRate, int termMonths) {
		Client client = clientRepository.findById(clientId)
				.orElseThrow(() -> new RuntimeException("Client not found"));

		if (amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new RuntimeException("Amount must be greater than zero");
		}
		if (termMonths <= 0) {
			throw new RuntimeException("Term months must be greater than zero");
		}

		Credit credit = new Credit();
		credit.setClient(client);
		credit.setCategory(category);
		credit.setAmount(amount);
		credit.setInterestRate(interestRate);
		credit.setTermMonths(termMonths);
		credit.setStatus(CreditStatus.ACTIVE);
		credit.setGrantedAt(LocalDateTime.now());

		return creditRepository.save(credit);
	}

	public Credit getCreditById(Long id) {
		return creditRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Credit not found"));
	}

	public List<Credit> getCreditsByCategory(CreditCategory category) {
		return creditRepository.findByCategory(category);
	}

	public List<Credit> getAllCredits() {
		return creditRepository.findAll();
	}
}
