package spring.boot.learning.clients.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.boot.learning.clients.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
