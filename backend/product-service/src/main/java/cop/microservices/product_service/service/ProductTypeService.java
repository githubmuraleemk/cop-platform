package cop.microservices.product_service.service;

import java.util.List;


import cop.microservices.product_service.dto.ProductRequestDTO;
import cop.microservices.product_service.dto.ProductResponseDTO;
import cop.microservices.product_service.dto.ProductTypeStatsResponse;
import cop.microservices.product_service.entity.ProductType;

public interface ProductTypeService {
	
	ProductType createProductType(ProductType producttype);

    ProductType getProductTypeById(Integer productTypeId);

    List<ProductType> getAllProductTypes();

    ProductType updateProductType(ProductType producttype, Integer productId);

    String removeProductType(Integer productId);
    
    ProductTypeStatsResponse getStats();

}
