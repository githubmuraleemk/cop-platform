package cop.microservices.cart_service.dto;

import java.math.BigDecimal;

public class CartItemDto {
    private Integer productId;
    private Integer quantity;
    
    
	public Integer getProductId() {
		return productId;
	}
	public void setProductId(Integer productId) {
		this.productId = productId;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
    
    
    
}
