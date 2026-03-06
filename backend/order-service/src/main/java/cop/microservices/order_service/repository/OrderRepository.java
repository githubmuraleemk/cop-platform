package cop.microservices.order_service.repository;

import cop.microservices.order_service.entity.Order;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
	
	List<Order> findByCustomerId(Integer customerId);
	long countByStatus(String status);
}

