package cop.microservices.product_service.controller;

import cop.microservices.product_service.dto.ProductRequestDTO;
import cop.microservices.product_service.dto.ProductResponseDTO;
import cop.microservices.product_service.dto.ProductSnapshotDto;
import cop.microservices.product_service.dto.ProductStatsResponse;
import cop.microservices.product_service.dto.ProductTypeStatsResponse;
import cop.microservices.product_service.dto.StockDeductRequest;
import cop.microservices.product_service.service.ProductService;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {

	private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(
            @Valid @RequestBody ProductRequestDTO request) {
        return ResponseEntity.ok(productService.createProduct(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProduct(@PathVariable Integer id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PutMapping("/{id}")
	public ProductResponseDTO  updateProduct(@RequestBody ProductRequestDTO product, @PathVariable Integer id) {
		return productService.updateProduct(product, id);
	}
    
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Integer id) {
    	return productService.removeProduct(id);
    }
    
    @PostMapping("/stock/deduct")
    public ResponseEntity<Void> deductStock(
            @RequestBody List<StockDeductRequest> request) {

        productService.deductStock(request);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/stock/restore")
    public void restoreStock(@RequestBody List<StockDeductRequest> request) {
        productService.restoreStock(request);
    }
    
    @GetMapping("/{id}/snapshot")
    public ProductSnapshotDto getProductSnapshot(@PathVariable Integer id) {
        return productService.getProductSnapshot(id);
    }
    
    @GetMapping("/stats")
    public ProductStatsResponse getStats() {
        return productService.getStats();
    }

}

