package cop.microservices.cart_service.dto;

public class CartStatsResponse {
	
	private long totalCarts;
	private long activeCarts;
	
	public CartStatsResponse(long totalCarts, long activeCarts) {
		this.totalCarts = totalCarts;
		this.activeCarts = activeCarts;
		
	}
	public long getTotalCarts() { return totalCarts; }
	public long getActiveCarts() { return activeCarts; }

}
