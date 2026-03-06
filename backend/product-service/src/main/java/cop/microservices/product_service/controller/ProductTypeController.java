package cop.microservices.product_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import cop.microservices.product_service.dto.ProductTypeStatsResponse;
import cop.microservices.product_service.entity.ProductType;
import cop.microservices.product_service.service.ProductTypeService;

@RestController
@RequestMapping("/api/producttype")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductTypeController {
	private final ProductTypeService productTypeService;
	
	public ProductTypeController(ProductTypeService productTypeService) {
		this.productTypeService = productTypeService;
	}
		
	@PostMapping
	public ResponseEntity<ProductType> createProductType(@RequestBody ProductType productType) {
		return ResponseEntity.ok(productTypeService.createProductType(productType));		
	}
	
	@GetMapping("/{productTypeId}")
	public ResponseEntity<ProductType> getProductType(@PathVariable Integer productTypeId){
		return ResponseEntity.ok(productTypeService.getProductTypeById(productTypeId));
	}
	
	@GetMapping
	public ResponseEntity<List<ProductType>> getAllProductType(){
		return ResponseEntity.ok(productTypeService.getAllProductTypes());
	}
	
	@PutMapping("/{productTypeId}")
	public ResponseEntity<ProductType> updateProductType(@RequestBody ProductType productType,
			@PathVariable Integer productTypeId){
		return ResponseEntity.ok(productTypeService.updateProductType(productType, productTypeId));		
	}
	
	@DeleteMapping("/{productTypeId}")
	public String removeProductType(@PathVariable Integer productTypeId) {
		return productTypeService.removeProductType(productTypeId);
	}
	
	@GetMapping("/stats")
    public ProductTypeStatsResponse getStats() {
        return productTypeService.getStats();
    }

}
