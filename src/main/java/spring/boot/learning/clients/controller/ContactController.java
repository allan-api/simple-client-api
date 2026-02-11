package spring.boot.learning.clients.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring.boot.learning.clients.dto.ContactDTO;
import spring.boot.learning.clients.model.Client;
import spring.boot.learning.clients.model.Contact;
import spring.boot.learning.clients.repository.ClientRepository;
import spring.boot.learning.clients.repository.ContactRepository;

import java.util.Optional;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private ClientRepository clientRepository;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid ContactDTO contactDTO) {
        Optional<Client> clientOptional = clientRepository.findById(contactDTO.getClientId());

        if(clientOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Client not found");
        }

        Contact contact = new Contact();
        contact.setClients(clientOptional.get());
        contact.setEmail(contactDTO.getEmail());
        contact.setTelefone(contactDTO.getTelefone());

        contactRepository.save(contact);

        return ResponseEntity.status(HttpStatus.CREATED).body(contact);
    }
}
