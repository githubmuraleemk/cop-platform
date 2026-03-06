package cop.microservices.cart_service.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cop.microservices.cart_service.dto.ActiveCartResponse;
import cop.microservices.cart_service.dto.AddToCartRequest;
import cop.microservices.cart_service.dto.CartResponse;
import cop.microservices.cart_service.dto.CartResponseDto;
import cop.microservices.cart_service.dto.CartStatsResponse;
import cop.microservices.cart_service.dto.UpdateCartItemRequest;
import cop.microservices.cart_service.service.CartService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:4200")
@Validated
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{customerId}")
    public CartResponse getCart(@PathVariable Integer customerId) {
        return cartService.getCartByCustomerId(customerId);
    }

    @PostMapping("/add")
    public CartResponse addItem(@Valid @RequestBody AddToCartRequest request) {
        return cartService.addItem(request);
    }

    @PutMapping("/{customerId}/item/{productId}")
    public CartResponse updateItem(
            @PathVariable Integer customerId,
            @PathVariable Integer productId,
            @Valid @RequestBody UpdateCartItemRequest request) {

        return cartService.updateItem(customerId, productId, request.getQuantity());
    }

    @DeleteMapping("/{customerId}/item/{productId}")
    public void removeItem(@PathVariable Integer customerId,
                           @PathVariable Integer productId) {
        cartService.removeItem(customerId, productId);
    }

    /*
    @DeleteMapping("/{customerId}/clear")
    public void clearCart(@PathVariable Integer customerId) {
        cartService.clearCart(customerId);
    }
    
    
    @DeleteMapping("/{cartId}")
    public void clearCart(@PathVariable Integer cartId) {
        cartService.clearCart(cartId);
    }
    */
    
    @DeleteMapping("/clear/{customerId}")
    public void clearCart(@PathVariable Integer customerId) {
        cartService.clearCart(customerId);
    }
    
    @GetMapping("/active")
    public List<ActiveCartResponse> getActiveCarts() {
        return cartService.getActiveCarts();
    }
    
    @GetMapping("/order/{customerId}")
    public CartResponseDto getCartForOrder(@PathVariable Integer customerId) {
        return cartService.getCartForOrder(customerId);
    }
    
    @GetMapping("/stats")
    public CartStatsResponse getStats() {
    	return cartService.getStats();
    }
}

