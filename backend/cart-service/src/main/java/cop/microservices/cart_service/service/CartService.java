package cop.microservices.cart_service.service;

import java.util.List;

import cop.microservices.cart_service.dto.ActiveCartResponse;
import cop.microservices.cart_service.dto.AddToCartRequest;
import cop.microservices.cart_service.dto.CartResponse;
import cop.microservices.cart_service.dto.CartResponseDto;
import cop.microservices.cart_service.dto.CartStatsResponse;

public interface CartService {

    CartResponse getCartByCustomerId(Integer customerId);

    CartResponse addItem(AddToCartRequest request);

    CartResponse updateItem(Integer customerId, Integer productId, Integer quantity);

    void removeItem(Integer customerId, Integer productId);

    void clearCart(Integer customerId);
    
    List<ActiveCartResponse> getActiveCarts();
    
    CartResponseDto getCartForOrder(Integer customerId);
    
    CartStatsResponse getStats();
}

