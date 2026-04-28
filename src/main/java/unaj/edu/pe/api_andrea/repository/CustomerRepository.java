package unaj.edu.pe.api_andrea.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import unaj.edu.pe.api_andrea.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByCorreo(String correo);
}