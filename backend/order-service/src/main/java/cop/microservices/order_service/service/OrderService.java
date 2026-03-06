package cop.microservices.order_service.service;

import cop.microservices.order_service.dto.OrderRequestDTO;
import cop.microservices.order_service.dto.OrderResponseDTO;
import cop.microservices.order_service.dto.OrderStatsResponse;
import cop.microservices.order_service.dto.OrderSummaryResponse;

import java.util.List;

public interface OrderService {

    OrderResponseDTO createOrder(OrderRequestDTO request);

    OrderResponseDTO getOrderById(Integer orderId);

    List<OrderResponseDTO> getAllOrders();
    
    OrderResponseDTO updateOrder(OrderRequestDTO request, Integer orderId);
    
    //String deleteOrder(Integer orderId);
    
    List<OrderSummaryResponse> getOrderSummaries();
    
    // new – cart driven
    OrderResponseDTO placeOrder(Integer authUserId);
    
    OrderResponseDTO cancelOrder(Integer orderId, Integer authUserId);
    
    List<OrderResponseDTO> getOrdersByCustomerId(Integer customerId);
    
    OrderStatsResponse getStats();
}

