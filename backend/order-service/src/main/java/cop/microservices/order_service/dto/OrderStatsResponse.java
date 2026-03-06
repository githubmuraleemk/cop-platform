package cop.microservices.order_service.dto;

public class OrderStatsResponse {

    private long totalOrders;
    private long completedOrders;
    private long cancelledOrders;

    public OrderStatsResponse(long totalOrders, long completedOrders, long cancelledOrders) {
        this.totalOrders = totalOrders;
        this.completedOrders = completedOrders;
        this.cancelledOrders = cancelledOrders;
    }

    public long getTotalOrders() { return totalOrders; }
    public long getCompletedOrders() { return completedOrders; }
    public long getCancelledOrders() { return cancelledOrders; }
}
