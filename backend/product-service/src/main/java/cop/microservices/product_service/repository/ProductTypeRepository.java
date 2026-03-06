package cop.microservices.product_service.repository;

import cop.microservices.product_service.entity.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductTypeRepository extends JpaRepository<ProductType, Integer> {
	long countByStatus(String status);
}

