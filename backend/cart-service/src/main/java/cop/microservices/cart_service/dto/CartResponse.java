package cop.microservices.cart_service.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CartResponse {

    private Integer cartId;
    private Integer customerId;
    private String status;
    private List<CartItemResponse> items;
    
    
    
	public CartResponse(Integer cartId, Integer customerId, String status, List<CartItemResponse> items) {
		super();
		this.cartId = cartId;
		this.customerId = customerId;
		this.status = status;
		this.items = items;
	}
	public Integer getCartId() {
		return cartId;
	}
	public void setCartId(Integer cartId) {
		this.cartId = cartId;
	}
	public Integer getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public List<CartItemResponse> getItems() {
		return items;
	}
	public void setItems(List<CartItemResponse> items) {
		this.items = items;
	}
    
    
}
