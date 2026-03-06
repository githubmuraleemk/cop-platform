package cop.microservices.admin_dashboard_service.dto;


public class CustomerStatsDTO {

    private long totalCustomers;
    private long activeCustomers;
    
	public CustomerStatsDTO() {
	}
	
	

	public CustomerStatsDTO(long totalCustomers, long activeCustomers) {
		this.totalCustomers = totalCustomers;
		this.activeCustomers = activeCustomers;
	}



	public long getTotalCustomers() {
		return totalCustomers;
	}

	public void setTotalCustomers(long totalCustomers) {
		this.totalCustomers = totalCustomers;
	}

	public long getActiveCustomers() {
		return activeCustomers;
	}

	public void setActiveCustomers(long activeCustomers) {
		this.activeCustomers = activeCustomers;
	}    
    

}
