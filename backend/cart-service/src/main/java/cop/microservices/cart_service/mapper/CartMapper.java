package cop.microservices.cart_service.mapper;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import cop.microservices.cart_service.dto.CartItemDto;
import cop.microservices.cart_service.dto.CartResponseDto;
import cop.microservices.cart_service.entity.Cart;

@Component
public class CartMapper {

    public CartResponseDto mapToDto(Cart cart) {
        CartResponseDto dto = new CartResponseDto();
        dto.setUserId(cart.getCustomerId());
        dto.setItems(
            cart.getItems().stream()
                .map(i -> {
                    CartItemDto item = new CartItemDto();
                    item.setProductId(i.getProductId());
                    item.setQuantity(i.getQuantity());
                    
                    return item;
                })
                .collect(Collectors.toList())
        );
        return dto;
    }
}
