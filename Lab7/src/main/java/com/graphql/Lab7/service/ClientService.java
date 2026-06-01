package com.graphql.Lab7.service;

import com.graphql.Lab7.entity.Client;
import com.graphql.Lab7.repository.ClientRepository;
import org.springframework.stereotype.Service;

@Service
public class ClientService {

	private final ClientRepository clientRepository;

	public ClientService(ClientRepository clientRepository) {
		this.clientRepository = clientRepository;
	}

	public Client registerClient(String fullName, String documentId, String email) {
		if (clientRepository.findByDocumentId(documentId).isPresent()) {
			throw new RuntimeException("Client with documentId already exists: " + documentId);
		}
		Client client = new Client();
		client.setFullName(fullName);
		client.setDocumentId(documentId);
		client.setEmail(email);
		return clientRepository.save(client);
	}

	public Client getClientById(Long id) {
		return clientRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Client not found"));
	}
}
