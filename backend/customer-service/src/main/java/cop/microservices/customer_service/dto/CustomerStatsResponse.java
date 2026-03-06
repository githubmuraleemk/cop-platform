package cop.microservices.customer_service.dto;

public class CustomerStatsResponse {

    private long totalCustomers;
    private long activeCustomers;

    public CustomerStatsResponse(long totalCustomers, long activeCustomers) {
        this.totalCustomers = totalCustomers;
        this.activeCustomers = activeCustomers;
    }

    public long getTotalCustomers() { return totalCustomers; }
    public long getActiveCustomers() { return activeCustomers; }
}