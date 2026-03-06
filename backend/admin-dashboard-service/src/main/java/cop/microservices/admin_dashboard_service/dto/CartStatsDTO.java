package cop.microservices.admin_dashboard_service.dto;


public class CartStatsDTO {

    private long totalCarts;
    private long activeCarts;
    
	public CartStatsDTO() {
	}
	
	

	public CartStatsDTO(long totalCarts, long activeCarts) {
		this.totalCarts = totalCarts;
		this.activeCarts = activeCarts;
	}



	public long getTotalCarts() {
		return totalCarts;
	}

	public void setTotalCarts(long totalCarts) {
		this.totalCarts = totalCarts;
	}

	public long getActiveCarts() {
		return activeCarts;
	}

	public void setActiveCarts(long activeCarts) {
		this.activeCarts = activeCarts;
	}	
    

}
