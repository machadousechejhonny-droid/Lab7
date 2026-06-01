package com.graphql.Lab7.controller;

import com.graphql.Lab7.entity.Client;
import com.graphql.Lab7.service.ClientService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class ClientController {

	private final ClientService clientService;

	public ClientController(ClientService clientService) {
		this.clientService = clientService;
	}

	@QueryMapping
	public Client clientById(@Argument Long id) {
		return clientService.getClientById(id);
	}

	@MutationMapping
	public Client registerClient(@Argument String fullName, @Argument String documentId,
			@Argument String email) {
		return clientService.registerClient(fullName, documentId, email);
	}
}
