package com.graphql.Lab7.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "credit")
public class Credit {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Enumerated(EnumType.STRING)
	private CreditCategory category;

	private BigDecimal amount;

	private BigDecimal interestRate;

	private int termMonths;

	@Enumerated(EnumType.STRING)
	private CreditStatus status;

	private LocalDateTime grantedAt;

	@ManyToOne
	@JoinColumn(name = "client_id")
	private Client client;
}
