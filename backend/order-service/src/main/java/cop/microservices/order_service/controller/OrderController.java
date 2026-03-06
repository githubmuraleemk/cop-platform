package cop.microservices.order_service.controller;

import cop.microservices.order_service.dto.OrderRequestDTO;
import cop.microservices.order_service.dto.OrderResponseDTO;
import cop.microservices.order_service.dto.OrderStatsResponse;
import cop.microservices.order_service.dto.OrderSummaryResponse;
import cop.microservices.order_service.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(
            @RequestBody OrderRequestDTO request) {
        return ResponseEntity.ok(orderService.createOrder(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getOrder(@PathVariable Integer id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByCustomer(
            @PathVariable Integer customerId) {

        return ResponseEntity.ok(
                orderService.getOrdersByCustomerId(customerId)
        );
    }
    
    @PutMapping("/{id}")
	public OrderResponseDTO  updateProduct(@RequestBody OrderRequestDTO order, @PathVariable Integer id) {
		return orderService.updateOrder(order, id);
	}
    
    @GetMapping("/summary")
    public List<OrderSummaryResponse> getOrderSummaries() {
        return orderService.getOrderSummaries();
    }
    
    @PostMapping("/place")
    public ResponseEntity<OrderResponseDTO> placeOrder(
            @RequestHeader("X-User-Id") Integer authUserId) {   	

        return ResponseEntity.ok(orderService.placeOrder(authUserId));
    }
    
    @PostMapping("/{orderId}/cancel")
    public ResponseEntity<OrderResponseDTO> cancelOrder(
            @PathVariable Integer orderId,
            @RequestHeader("X-User-Id") Integer authUserId
    ) {
        return ResponseEntity.ok(orderService.cancelOrder(orderId, authUserId));
    }
    
    @GetMapping("/stats")
    public OrderStatsResponse getStats() {
        return orderService.getStats();
    }

        
}

