package cop.microservices.cart_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import cop.microservices.cart_service.dto.ActiveCartResponse;
import cop.microservices.cart_service.dto.AddToCartRequest;
import cop.microservices.cart_service.dto.CartItemDto;
import cop.microservices.cart_service.dto.CartItemResponse;
import cop.microservices.cart_service.dto.CartResponse;
import cop.microservices.cart_service.dto.CartResponseDto;
import cop.microservices.cart_service.dto.CartStatsResponse;
import cop.microservices.cart_service.entity.Cart;
import cop.microservices.cart_service.entity.CartItem;
import cop.microservices.cart_service.exception.CartItemNotFoundException;
import cop.microservices.cart_service.exception.CartNotFoundException;
import cop.microservices.cart_service.repository.CartItemRepository;
import cop.microservices.cart_service.repository.CartRepository;
import cop.microservices.cart_service.service.CartService;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    public CartServiceImpl(CartRepository cartRepository,
                           CartItemRepository cartItemRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
    }

    private Cart getOrCreateCart(Integer customerId) {
        return cartRepository.findByCustomerId(customerId)
                .orElseGet(() -> {
                    Cart cart = new Cart();
                    cart.setCustomerId(customerId);
                    return cartRepository.save(cart);
                });
    }

    @Override
    public CartResponse getCartByCustomerId(Integer customerId) {
        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new CartNotFoundException("Cart not found"));

        return mapToResponse(cart);
    }

    @Override
    public CartResponse addItem(AddToCartRequest request) {
        Cart cart = getOrCreateCart(request.getCustomerId());

        CartItem item = cartItemRepository
                .findByCartAndProductId(cart, request.getProductId())
                .orElse(null);

        if (item == null) {
            item = new CartItem();
            item.setCart(cart);
            item.setProductId(request.getProductId());
            item.setQuantity(request.getQuantity());
            cart.getItems().add(item);
        } else {
            item.setQuantity(item.getQuantity() + request.getQuantity());
        }

        cartRepository.save(cart);
        return mapToResponse(cart);
    }

    @Override
    public CartResponse updateItem(Integer customerId, Integer productId, Integer quantity) {
        Cart cart = getOrCreateCart(customerId);

        CartItem item = cartItemRepository
                .findByCartAndProductId(cart, productId)
                .orElseThrow(() -> new CartItemNotFoundException("Item not found"));

        item.setQuantity(quantity);
        cartRepository.save(cart);

        return mapToResponse(cart);
    }

    @Override
    public void removeItem(Integer customerId, Integer productId) {
        Cart cart = getOrCreateCart(customerId);

        CartItem item = cartItemRepository
                .findByCartAndProductId(cart, productId)
                .orElseThrow(() -> new CartItemNotFoundException("Item not found"));

        cart.getItems().remove(item);
    }

    /*@Override    
    public void clearCart(Integer customerId) {
        Cart cart = getOrCreateCart(customerId);
        cart.getItems().clear();
    }
    */
    @Override
    public void clearCart(Integer customerId) {
        Cart cart = cartRepository.findByCustomerId(customerId)
            .orElseThrow(() -> new CartNotFoundException("Cart not found"));
        cart.getItems().clear();
    }

    private CartResponse mapToResponse(Cart cart) {
        List<CartItemResponse> items = cart.getItems().stream()
                .map(i -> new CartItemResponse(i.getProductId(), i.getQuantity()))
                .toList();

        return new CartResponse(
                cart.getCartId(),
                cart.getCustomerId(),
                cart.getStatus(),
                items
        );
    }
    
    @Override
    public List<ActiveCartResponse> getActiveCarts() {

        return cartRepository.findByStatus("ACTIVE")
                .stream()
                .map(cart -> new ActiveCartResponse(
                        cart.getCartId(),
                        cart.getCustomerId(),
                        cart.getItems().size()   // numberOfItems
                ))
                .toList();
    }
    
    
    
    @Override
    public CartResponseDto getCartForOrder(Integer customerId) {

        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new CartNotFoundException("Cart not found"));

        return mapToInterServiceDto(cart);
    }
    
    private CartResponseDto mapToInterServiceDto(Cart cart) {

        CartResponseDto dto = new CartResponseDto();
        dto.setCartId(cart.getCartId());
        dto.setUserId(cart.getCustomerId());

        dto.setItems(
            cart.getItems().stream()
                .map(i -> {
                    CartItemDto item = new CartItemDto();
                    item.setProductId(i.getProductId());
                    item.setQuantity(i.getQuantity());
                    return item;
                })
                .toList()
        );

        return dto;
    }
    
    @Override
    public CartStatsResponse getStats() {
    	long total = cartRepository.count();
    	long active = cartRepository.countByStatus("ACTIVE");
    	return new CartStatsResponse(total,active);
    }

}

