package cop.microservices.product_service.dto;

public class ProductTypeStatsResponse {

    private long totalProductTypes;
    private long totalActiveProductTypes;

    public ProductTypeStatsResponse(long totalProductTypes, long totalActiveProductTypes) {
        this.totalProductTypes = totalProductTypes;
        this.totalActiveProductTypes = totalActiveProductTypes;
    }

    public long getTotalProductTypes() { return totalProductTypes; }
    public long getTotalActiveProductTypes() { return totalActiveProductTypes; }
}

