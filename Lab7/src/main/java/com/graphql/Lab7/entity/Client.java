package com.graphql.Lab7.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "client")
public class Client {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String fullName;

	@Column(unique = true)
	private String documentId;

	private String email;

	@OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
	private List<Credit> credits = new ArrayList<>();
}
