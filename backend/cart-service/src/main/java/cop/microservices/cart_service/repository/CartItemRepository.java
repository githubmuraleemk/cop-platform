package cop.microservices.cart_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cop.microservices.cart_service.entity.Cart;
import cop.microservices.cart_service.entity.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {

    Optional<CartItem> findByCartAndProductId(Cart cart, Integer productId);
}
