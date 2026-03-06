package cop.microservices.product_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;


import cop.microservices.product_service.dto.ProductTypeStatsResponse;
import cop.microservices.product_service.entity.ProductType;
import cop.microservices.product_service.repository.ProductRepository;
import cop.microservices.product_service.repository.ProductTypeRepository;
import cop.microservices.product_service.service.ProductTypeService;

@Service
public class ProductTypeServiceImpl implements ProductTypeService {

	private final ProductTypeRepository productTypeRepository;

	public ProductTypeServiceImpl(ProductTypeRepository productTypeRepository) {
		this.productTypeRepository = productTypeRepository;
	}

	@Override
	public ProductType createProductType(ProductType producttype) {
		return productTypeRepository.save(producttype);
	}

	@Override
	public ProductType getProductTypeById(Integer productTypeId) {
		
		ProductType productType = productTypeRepository.findById(productTypeId)
				.orElseThrow(() ->
                new RuntimeException("ProductType not found with id: " + productTypeId));
		return productType;
	}

	@Override
	public List<ProductType> getAllProductTypes(){
		return productTypeRepository.findAll();
	}

	@Override
	public ProductType updateProductType(ProductType producttype, Integer productTypeId) {
		ProductType productTypeData = productTypeRepository.findById(productTypeId)
				.orElseThrow(() ->
                new RuntimeException("ProductType not found with id: " + productTypeId));
		productTypeData.setProductType(producttype.getProductType());
		productTypeData.setStatus(producttype.getStatus());
		return productTypeRepository.save(productTypeData);
	}

	public String removeProductType(Integer productTypeId) {
		ProductType productType = productTypeRepository.findById(productTypeId)
				.orElseThrow(() ->
                new RuntimeException("ProductType not found with id: " + productTypeId));
		
		productTypeRepository.delete(productType);
		return "ProductType removed successfully";
		
	}
	
	@Override
	public ProductTypeStatsResponse getStats() {

	    long total = productTypeRepository.count();
	    long completed = productTypeRepository.countByStatus("ACTIVE");

	    return new ProductTypeStatsResponse(total, completed);
	}

}
