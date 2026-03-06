package cop.microservices.product_service.repository;

import cop.microservices.product_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
	
	long countByStatus(String status);
}

