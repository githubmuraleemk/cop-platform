package cop.microservices.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import cop.microservices.order_service.dto.cart.CartResponseDto;

@FeignClient(name = "CART-SERVICE")
public interface CartClient {

    @GetMapping("/api/cart/order/{userId}")
    CartResponseDto getCartForOrder(@PathVariable("userId") Integer userId);

    /*
    @DeleteMapping("/api/cart/clear/{userId}")
    void clearCart(@PathVariable("userId") Integer userId);
    
    
    @DeleteMapping("/api/cart/{cartId}")
    void clearCart(@PathVariable("cartId") Integer cartId);
    */
    
    @DeleteMapping("/api/cart/clear/{customerId}")
    void clearCart(@PathVariable Integer customerId);
}