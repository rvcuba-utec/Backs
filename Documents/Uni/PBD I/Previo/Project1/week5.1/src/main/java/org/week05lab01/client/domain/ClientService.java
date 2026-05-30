package org.week05lab01.client.domain;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.week05lab01.client.infrastructure.ClientRepository;

@Service
public class ClientService {
	@Autowired
	private final ClientRepository clientRepository;

	public ClientService(ClientRepository clientRepository) {
		this.clientRepository = clientRepository;
	}

	public List<Client> getAllClients() {
		return clientRepository.findAll();
	}

	public void addClient(Client newClient) {
		clientRepository.save(newClient);
		;
	}
}
