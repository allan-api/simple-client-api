package spring.boot.learning.clients.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ContactResponseDTO {
    private Long id;
    private String email;
    private String telefone;
    private Long clientId;
}
