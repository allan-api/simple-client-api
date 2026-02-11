package spring.boot.learning.clients.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.boot.learning.clients.model.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
