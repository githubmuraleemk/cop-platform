package cop.microservices.order_service.dto.cart;

import java.util.List;

public class CartResponseDto {

    private Integer cartId;
    private Integer customerId;
    
	//private Integer userId;
    private List<CartItemDto> items;
    //private Double totalAmount;
    
	public Integer getCartId() {
		return cartId;
	}
	public void setCartId(Integer cartId) {
		this.cartId = cartId;
	}
	
	public List<CartItemDto> getItems() {
		return items;
	}
	public void setItems(List<CartItemDto> items) {
		this.items = items;
	}
	
	public Integer getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}
	

    
}

