package cop.microservices.admin_dashboard_service.dto;


public class ProductTypeStatsDTO {

    private long totalProductTypes;
    private long totalActiveProductTypes;
    
	public ProductTypeStatsDTO() {
	}
	
	

	public ProductTypeStatsDTO(long totalProductTypes, long totalActiveProductTypes) {
		this.totalProductTypes = totalProductTypes;
		this.totalActiveProductTypes = totalActiveProductTypes;
	}



	public long getTotalProductTypes() {
		return totalProductTypes;
	}

	public void setTotalProductTypes(long totalProductTypes) {
		this.totalProductTypes = totalProductTypes;
	}

	public long getTotalActiveProductTypes() {
		return totalActiveProductTypes;
	}

	public void setTotalActiveProductTypes(long totalActiveProductTypes) {
		this.totalActiveProductTypes = totalActiveProductTypes;
	}
	
	   

}
