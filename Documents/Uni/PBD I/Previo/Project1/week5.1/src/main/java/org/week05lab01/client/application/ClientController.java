package org.week05lab01.client.application;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.week05lab01.client.domain.Client;
import org.week05lab01.client.domain.ClientService;

@RestController
@RequestMapping("/client")
public class ClientController {
	@Autowired
	private final ClientService clientService;

	public ClientController(ClientService clientService) {
		this.clientService = clientService;
	}

	@GetMapping
	public ResponseEntity<List<Client>> getAllClients() {
		return ResponseEntity.ok(clientService.getAllClients());
	}

	@PostMapping
	public ResponseEntity<Void> createClient(@RequestBody Client newClient) {
		clientService.addClient(newClient);
		return ResponseEntity.status(HttpStatusCode.valueOf(201)).build();
	}
}
