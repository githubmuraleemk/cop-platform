package cop.microservices.cart_service.dto;

public class ActiveCartResponse {

    private Integer cartId;
    private Integer customerId;
    private Integer numberOfItems;
    
    
	public ActiveCartResponse(Integer cartId, Integer customerId, Integer numberOfItems) {
		super();
		this.cartId = cartId;
		this.customerId = customerId;
		this.numberOfItems = numberOfItems;
	}

	
	public Integer getNumberOfItems() {
		return numberOfItems;
	}
	public void setNumberOfItems(Integer numberOfItems) {
		this.numberOfItems = numberOfItems;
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
    
}

