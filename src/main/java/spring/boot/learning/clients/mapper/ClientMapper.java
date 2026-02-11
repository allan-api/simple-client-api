package spring.boot.learning.clients.mapper;

import spring.boot.learning.clients.dto.ClientResponseDTO;
import spring.boot.learning.clients.dto.ContactResponseDTO;
import spring.boot.learning.clients.model.Client;

import java.util.List;
import java.util.stream.Collectors;

public class ClientMapper {

    public static ClientResponseDTO toDTO(Client client) {
        ClientResponseDTO dto = new ClientResponseDTO();
        dto.setId(client.getId());
        dto.setNome(client.getNome());

        List<ContactResponseDTO> contatos = client.getContacts()
                .stream()
                .map(c -> {
                    ContactResponseDTO contactDTO = new ContactResponseDTO();
                    contactDTO.setId(c.getId());
                    contactDTO.setTelefone(c.getTelefone());
                    contactDTO.setEmail(c.getEmail());

                    return contactDTO;
                }).collect(Collectors.toList());

        dto.setContacts(contatos);

        return dto;
    }
}
