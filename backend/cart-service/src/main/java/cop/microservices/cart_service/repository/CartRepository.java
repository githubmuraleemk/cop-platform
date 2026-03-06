
package cop.microservices.cart_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cop.microservices.cart_service.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Integer> {

    Optional<Cart> findByCustomerId(Integer customerId);
    List<Cart> findByStatus(String status);
    long countByStatus(String status);
}

