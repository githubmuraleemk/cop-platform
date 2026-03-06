package cop.microservices.admin_dashboard_service.dto;


public class OrderStatsDTO {

    private long totalOrders;
    private long completedOrders;
    private long cancelledOrders;
    
	public OrderStatsDTO() {
	}
	
	

	public OrderStatsDTO(long totalOrders, long completedOrders, long cancelledOrders) {
		this.totalOrders = totalOrders;
		this.completedOrders = completedOrders;
		this.cancelledOrders = cancelledOrders;
	}

	public long getTotalOrders() {
		return totalOrders;
	}

	public void setTotalOrders(long totalOrders) {
		this.totalOrders = totalOrders;
	}

	public long getCompletedOrders() {
		return completedOrders;
	}

	public void setCompletedOrders(long completedOrders) {
		this.completedOrders = completedOrders;
	}

	public long getCancelledOrders() {
		return cancelledOrders;
	}

	public void setCancelledOrders(long cancelledOrders) {
		this.cancelledOrders = cancelledOrders;
	}	
	    

}
