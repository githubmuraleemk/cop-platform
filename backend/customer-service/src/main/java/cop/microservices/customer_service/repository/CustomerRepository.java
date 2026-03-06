package cop.microservices.customer_service.repository;


import cop.microservices.customer_service.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    Optional<Customer> findByAuthUserId(Integer authUserId);

    Optional<Customer> findByEmail(String email);
    
    long countByStatus(String status);
        
}

