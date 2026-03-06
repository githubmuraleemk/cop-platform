package cop.microservices.order_service.dto.cart;

public class CartItemDto {

    private Integer productId;
    private Integer quantity;
    //private Double price;
    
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

