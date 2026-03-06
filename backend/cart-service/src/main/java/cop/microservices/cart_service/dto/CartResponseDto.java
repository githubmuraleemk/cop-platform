package cop.microservices.cart_service.dto;

import java.util.List;

public class CartResponseDto {
	private Integer cartId;
    private Integer userId;
    private List<CartItemDto> items;
    
    
	public Integer getCartId() {
		return cartId;
	}
	public void setCartId(Integer cartId) {
		this.cartId = cartId;
	}
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public List<CartItemDto> getItems() {
		return items;
	}
	public void setItems(List<CartItemDto> items) {
		this.items = items;
	}
    
    
}
