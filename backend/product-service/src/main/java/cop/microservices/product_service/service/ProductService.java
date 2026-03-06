package cop.microservices.product_service.service;

import cop.microservices.product_service.dto.ProductRequestDTO;
import cop.microservices.product_service.dto.ProductResponseDTO;
import cop.microservices.product_service.dto.ProductSnapshotDto;
import cop.microservices.product_service.dto.ProductStatsResponse;
import cop.microservices.product_service.dto.ProductTypeStatsResponse;
import cop.microservices.product_service.dto.StockDeductRequest;

import java.util.List;

public interface ProductService {

	ProductResponseDTO createProduct(ProductRequestDTO productRequest);

    ProductResponseDTO getProductById(Integer productId);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO updateProduct(ProductRequestDTO productRequest, Integer productId);

    String removeProduct(Integer productId);
    
    void deductStock(List<StockDeductRequest> items);
    
    void restoreStock(List<StockDeductRequest> items);
    
    ProductSnapshotDto getProductSnapshot(Integer productId);
    
    ProductStatsResponse getStats();    
    
}

