package cop.microservices.order_service.service.impl;

import cop.microservices.order_service.Exception.CartEmptyException;
import cop.microservices.order_service.Exception.CustomerNotActiveException;
import cop.microservices.order_service.Exception.InsufficientStockException;
import cop.microservices.order_service.Exception.OrderPlacementException;
import cop.microservices.order_service.client.CartClient;
import cop.microservices.order_service.client.CustomerClient;
import cop.microservices.order_service.client.ProductClient;
import cop.microservices.order_service.dto.*;
import cop.microservices.order_service.dto.cart.CartItemDto;
import cop.microservices.order_service.dto.cart.CartResponseDto;
import cop.microservices.order_service.dto.customer.CustomerResponseDto;
import cop.microservices.order_service.dto.customer.CustomerSnapshotDto;
import cop.microservices.order_service.dto.product.ProductResponseDto;
import cop.microservices.order_service.dto.product.ProductSnapshotDto;
import cop.microservices.order_service.dto.product.StockDeductRequest;
import cop.microservices.order_service.entity.*;
import cop.microservices.order_service.repository.OrderRepository;
import cop.microservices.order_service.service.OrderService;
import feign.FeignException;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Transactional
@Service
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepository;
	private final CartClient cartClient;
	private final CustomerClient customerClient;
	private final ProductClient productClient;

	/*
	 * public OrderServiceImpl(OrderRepository orderRepository) {
	 * this.orderRepository = orderRepository; }
	 */

	public OrderServiceImpl(OrderRepository orderRepository, CartClient cartClient, CustomerClient customerClient,
			ProductClient productClient) {

		this.orderRepository = orderRepository;
		this.cartClient = cartClient;
		this.customerClient = customerClient;
		this.productClient = productClient;
	}

	@Override
	public OrderResponseDTO createOrder(OrderRequestDTO request) {

		Order order = new Order();
		order.setCustomerId(request.getCustomerId());
		order.setOrderDate(LocalDateTime.now());
		order.setStatus("CREATED");

		List<OrderItem> items = request.getOrderItems().stream().map(itemDto -> {
			OrderItem item = new OrderItem();
			item.setProductId(itemDto.getProductId());
			item.setQuantity(itemDto.getQuantity());
			item.setPrice(itemDto.getPrice());
			item.setStatus("ACTIVE");
			item.setOrder(order);
			return item;
		}).collect(Collectors.toList());

		order.setOrderItems(items);

		BigDecimal totalAmount = items.stream().map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		order.setTotalAmount(totalAmount);

		Order savedOrder = orderRepository.save(order);
		return mapToResponse(savedOrder);
	}

	@Override
	public OrderResponseDTO getOrderById(Integer orderId) {
		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found with id " + orderId));
		return mapToResponse(order);
	}
	
	@Override
	public List<OrderResponseDTO> getOrdersByCustomerId(Integer customerId) {

	    List<Order> orders = orderRepository.findByCustomerId(customerId);

	    if (orders.isEmpty()) {
	        throw new RuntimeException("No orders found for customer id " + customerId);
	    }

	    return orders.stream()
	            .map(this::mapToResponse)
	            .toList();
	}

	@Override
	public List<OrderResponseDTO> getAllOrders() {
		return orderRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
	}

	private BigDecimal calculateTotalAmount(List<OrderItemRequestDTO> items) {

		return items.stream().map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
				.reduce(BigDecimal.ZERO, BigDecimal::add);
	}

	@Override
	public OrderResponseDTO updateOrder(OrderRequestDTO request, Integer orderId) {

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

		// 1️⃣ Update parent fields
		order.setCustomerId(request.getCustomerId());
		// order.setTotalAmount(request.getTotalAmount());
		order.setStatus(request.getStatus());

		// 2️⃣ Handle child collection safely
		order.getOrderItems().clear();

		for (OrderItemRequestDTO itemDto : request.getOrderItems()) {

			OrderItem item = new OrderItem();
			item.setProductId(itemDto.getProductId());
			item.setQuantity(itemDto.getQuantity());
			item.setPrice(itemDto.getPrice());
			item.setStatus(itemDto.getStatus());

			// IMPORTANT: owning side
			item.setOrder(order);

			order.getOrderItems().add(item);
		}

		// 🔐 SERVER-SIDE TOTAL CALCULATION
		BigDecimal total = calculateTotalAmount(request.getOrderItems());
		order.setTotalAmount(total);

		Order updatedOrder = orderRepository.save(order);

		return mapToResponse(updatedOrder);
	}

	@Override
	public List<OrderSummaryResponse> getOrderSummaries() {

		return orderRepository.findAll().stream().map(order -> new OrderSummaryResponse(order.getOrderId(),
				order.getCustomerId(), order.getOrderItems().size())).toList();
	}

	private OrderResponseDTO mapToResponse(Order order) {

		List<OrderItemResponseDTO> items = order.getOrderItems().stream().map(item -> {
			OrderItemResponseDTO dto = new OrderItemResponseDTO();
			dto.setProductId(item.getProductId());
			dto.setQuantity(item.getQuantity());
			dto.setPrice(item.getPrice());
			return dto;
		}).collect(Collectors.toList());

		OrderResponseDTO response = new OrderResponseDTO();
		response.setOrderId(order.getOrderId());
		response.setCustomerId(order.getCustomerId());
		response.setOrderDate(order.getOrderDate());
		response.setTotalAmount(order.getTotalAmount());
		response.setStatus(order.getStatus());
		response.setItems(items);

		return response;
	}

	@Override
	@Transactional
	public OrderResponseDTO placeOrder(Integer authUserId) {

		CustomerSnapshotDto customer = getAndValidateCustomer(authUserId);
		
		CartResponseDto cart = getAndValidateCart(customer.getCustomerId());
		//CartResponseDto cart = getAndValidateCart(customer.getAuthUserId());

		List<StockDeductRequest> stockRequests = prepareStockRequests(cart);

		Order order = null;

		try {

			deductStock(stockRequests);

			order = createAndSaveOrder(customer, cart);

			clearCustomerCart(customer.getCustomerId());

			completeOrder(order);

			return mapToResponse(order);

		} catch (Exception ex) {
			compensate(order, stockRequests);
			throw ex;
		}
	}

	//1. Customer validation
	private CustomerSnapshotDto getAndValidateCustomer(Integer authUserId) {
		CustomerSnapshotDto customer = customerClient.getCustomerSnapshot(authUserId);

		if (!"ACTIVE".equals(customer.getStatus())) {
			throw new CustomerNotActiveException(customer.getCustomerId());
		}
		return customer;
	}
	
	//2. Customer validation
	private CartResponseDto getAndValidateCart(Integer customerId) {
		CartResponseDto cart = cartClient.getCartForOrder(customerId);

		if (cart == null || cart.getItems().isEmpty()) {
			throw new CartEmptyException(customerId);
		}
		return cart;
	}
	
	//3. Stock preparation
	private List<StockDeductRequest> prepareStockRequests(CartResponseDto cart) {
		return cart.getItems().stream().map(i -> new StockDeductRequest(i.getProductId(), i.getQuantity())).toList();
	}
	
	//4. Stock preparation
	private void deductStock(List<StockDeductRequest> stockRequests) {
		try {
			productClient.deductStock(stockRequests);
		} catch (FeignException.BadRequest ex) {
			throw new InsufficientStockException("Insufficient stock for one or more products");
		} catch (Exception ex) {
			throw new OrderPlacementException("Stock deduction failed");
		}
	}
	
	//5. Order creation
	private Order createAndSaveOrder(CustomerSnapshotDto customer, CartResponseDto cart) {

		Order order = new Order();
		order.setCustomerId(customer.getCustomerId());
		order.setOrderDate(LocalDateTime.now());
		order.setStatus("CREATED");
		order.setOrderItems(new ArrayList<>());

		BigDecimal totalAmount = BigDecimal.ZERO;

		for (CartItemDto cartItem : cart.getItems()) {

			ProductSnapshotDto product = productClient.getProduct(cartItem.getProductId());

			OrderItem item = new OrderItem();
			item.setProductId(product.getProductId());
			item.setQuantity(cartItem.getQuantity());
			item.setPrice(product.getPrice());
			item.setStatus("ACTIVE");
			item.setOrder(order);

			order.getOrderItems().add(item);

			totalAmount = totalAmount.add(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
		}

		order.setTotalAmount(totalAmount);

		return orderRepository.save(order);
	}

	//6. Clear cart
	private void clearCustomerCart(Integer customerId) {
		cartClient.clearCart(customerId);
	}
	
	//7. Complete order
	private void completeOrder(Order order) {
		order.setStatus("CONFIRMED");
		orderRepository.save(order);
	}
	
	//8. Saga compensation (single responsibility)
	private void compensate(Order order, List<StockDeductRequest> stockRequests) {

		if (stockRequests != null) {
			try {
				productClient.restoreStock(stockRequests);
			} catch (Exception ignored) {
			}
		}

		if (order != null && order.getOrderId() != null) {
			order.setStatus("FAILED");
			orderRepository.save(order);
		}
	}
	
	@Override
    @Transactional
    public OrderResponseDTO cancelOrder(Integer orderId, Integer authUserId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found with id: " + orderId)
                );
        
        CustomerSnapshotDto snapshot =
                customerClient.getCustomerSnapshot(authUserId);

        // Optional safety check
        if (!"ACTIVE".equals(snapshot.getStatus())) {
            throw new RuntimeException("Inactive customer cannot cancel order");
        }
                
     // 🔄 Convert authUserId → customerId
        Integer customerId = snapshot.getCustomerId();


        // 🔐 Ownership validation
        if (!order.getCustomerId().equals(customerId)) {
            throw new RuntimeException("You are not allowed to cancel this order");
        }

        // 🚦 Status validation
        if ("CANCELLED".equals(order.getStatus())) {
            throw new RuntimeException("Order already cancelled");
        }

        if (!List.of("CREATED", "CONFIRMED").contains(order.getStatus())) {
            throw new RuntimeException(
                    "Order cannot be cancelled in status: " + order.getStatus()
            );
        }

        // 🔁 Restore stock
        productClient.restoreStock(
                order.getOrderItems().stream()
                        .map(item -> new StockDeductRequest(
                                item.getProductId(),
                                item.getQuantity()
                        ))
                        .toList()
        );

        // ❌ Cancel order
        order.setStatus("CANCELLED");
        order.setCancelledDate(LocalDateTime.now());

        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }
	
	@Override
	public OrderStatsResponse getStats() {

	    long total = orderRepository.count();
	    long completed = orderRepository.countByStatus("COMPLETED");
	    long cancelled = orderRepository.countByStatus("CANCELLED");

	    return new OrderStatsResponse(total, completed, cancelled);
	}

}
