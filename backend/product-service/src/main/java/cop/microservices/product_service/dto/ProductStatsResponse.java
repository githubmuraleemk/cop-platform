package cop.microservices.product_service.dto;

public class ProductStatsResponse {

    private long totalProducts;
    private long totalActiveProducts;

    public ProductStatsResponse(long totalProducts, long totalActiveProducts ) {
        this.totalProducts = totalProducts;
        this.totalActiveProducts = totalActiveProducts;
    }

    public long getTotalProducts() { return totalProducts; }
    public long getTotalActiveProducts() { return totalActiveProducts; }
}
