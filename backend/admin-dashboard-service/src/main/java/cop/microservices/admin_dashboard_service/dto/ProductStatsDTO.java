package cop.microservices.admin_dashboard_service.dto;


public class ProductStatsDTO {

    private long totalProducts;
    private long totalActiveProducts;
    
	public ProductStatsDTO() {
	}
	
	

	public ProductStatsDTO(long totalProducts, long totalActiveProducts) {
		this.totalProducts = totalProducts;
		this.totalActiveProducts = totalActiveProducts;
	}



	public long getTotalProducts() {
		return totalProducts;
	}

	public void setTotalProducts(long totalProducts) {
		this.totalProducts = totalProducts;
	}

	public long getTotalActiveProducts() {
		return totalActiveProducts;
	}

	public void setTotalActiveProducts(long totalActiveProducts) {
		this.totalActiveProducts = totalActiveProducts;
	}
    
	

}
