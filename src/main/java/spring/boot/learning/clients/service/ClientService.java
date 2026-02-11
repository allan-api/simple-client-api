package spring.boot.learning.clients.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring.boot.learning.clients.dto.ClientDTO;
import spring.boot.learning.clients.dto.ClientResponseDTO;
import spring.boot.learning.clients.dto.ContactResponseDTO;
import spring.boot.learning.clients.mapper.ClientMapper;
import spring.boot.learning.clients.model.Client;
import spring.boot.learning.clients.model.Contact;
import spring.boot.learning.clients.repository.ClientRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public Client save(ClientDTO dto) {
        Client client = new Client();
        client.setNome(dto.getNome());

        if(dto.getContacts() != null && dto.getContacts().size() > 0) {
            List<Contact> contatos = dto.getContacts()
                    .stream()
                    .map(c -> {
                        Contact contact = new Contact();
                        contact.setEmail(c.getEmail());
                        contact.setTelefone(c.getTelefone());
                        contact.setClients(client);

                        return contact;
                    }).collect(Collectors.toList());

            client.setContacts(contatos);
        }

        return clientRepository.save(client);
    }

    public List<ClientResponseDTO> listAll() {
        return clientRepository.findAll().stream().map(ClientMapper::toDTO).collect(Collectors.toList());
    }

    public List<ContactResponseDTO> listContactByClientId(Long clientId) {
        Client client = clientRepository.findById(clientId)
                        .orElseThrow(() -> new RuntimeException("Client not found"));

        return client.getContacts().stream().map(c -> {
            ContactResponseDTO contactDTO = new ContactResponseDTO();

            contactDTO.setId(c.getId());
            contactDTO.setTelefone(c.getTelefone());
            contactDTO.setEmail(c.getEmail());
            contactDTO.setClientId(clientId);

            return contactDTO;
        }).collect(Collectors.toList());
    }
}
