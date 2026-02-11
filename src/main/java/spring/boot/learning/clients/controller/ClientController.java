package spring.boot.learning.clients.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring.boot.learning.clients.dto.ClientDTO;
import spring.boot.learning.clients.dto.ClientResponseDTO;
import spring.boot.learning.clients.dto.ContactResponseDTO;
import spring.boot.learning.clients.model.Client;
import spring.boot.learning.clients.service.ClientService;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<Client> create(@RequestBody @Valid ClientDTO clientDTO) {
        Client savedClient = clientService.save(clientDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedClient);
    }

    @GetMapping
    public ResponseEntity<List<ClientResponseDTO>> listAll() {
        return ResponseEntity.ok(clientService.listAll());
    }

    @GetMapping("/{clientId}/contatos")
    public ResponseEntity<List<ContactResponseDTO>> listContacts(@PathVariable Long clientId) {
        return ResponseEntity.ok(clientService.listContactByClientId(clientId));
    }
}
