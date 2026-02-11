package spring.boot.learning.clients.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = true, unique = true)
    private String telefone;
    @Column(nullable = true, unique = true)
    private String email;

    @ManyToOne
    @JoinColumn(name = "client_id")
    @JsonBackReference
    private Client clients;
}
