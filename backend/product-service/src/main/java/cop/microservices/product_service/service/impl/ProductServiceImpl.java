package cop.microservices.product_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cop.microservices.product_service.dto.ProductRequestDTO;
import cop.microservices.product_service.dto.ProductResponseDTO;
import cop.microservices.product_service.dto.ProductSnapshotDto;
import cop.microservices.product_service.dto.ProductStatsResponse;
import cop.microservices.product_service.dto.ProductTypeStatsResponse;
import cop.microservices.product_service.dto.StockDeductRequest;
import cop.microservices.product_service.entity.Product;
import cop.microservices.product_service.entity.ProductType;
import cop.microservices.product_service.repository.ProductRepository;
import cop.microservices.product_service.repository.ProductTypeRepository;
import cop.microservices.product_service.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductTypeRepository productTypeRepository;

    public ProductServiceImpl(ProductRepository productRepository,
                              ProductTypeRepository productTypeRepository) {
        this.productRepository = productRepository;
        this.productTypeRepository = productTypeRepository;
    }

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO request) {

        ProductType productType = productTypeRepository
                .findById(request.getProductTypeId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Product Type Id: " + request.getProductTypeId()));

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantityAvailable(request.getQuantityAvailable());
        product.setStatus("ACTIVE");
        product.setProductType(productType);

        Product savedProduct = productRepository.save(product);
        return mapToResponse(savedProduct);
    }

    @Override
    public ProductResponseDTO getProductById(Integer productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + productId));
        return mapToResponse(product);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDTO updateProduct(ProductRequestDTO request, Integer productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + productId));

        ProductType productType = productTypeRepository
                .findById(request.getProductTypeId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Product Type Id: " + request.getProductTypeId()));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantityAvailable(request.getQuantityAvailable());
        product.setProductType(productType);

        return mapToResponse(productRepository.save(product));
    }

    @Override
    public String removeProduct(Integer productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + productId));
        productRepository.delete(product);
        return "Product removed successfully for id " + productId;
    }

    // ---------- Mapping method ----------
    private ProductResponseDTO mapToResponse(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setProductId(product.getProductId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setQuantityAvailable(product.getQuantityAvailable());
        dto.setStatus(product.getStatus());

        dto.setProductTypeId(product.getProductType().getProductTypeId());
        dto.setProductType(product.getProductType().getProductType());

        return dto;
    }
    
    @Transactional
    public void deductStock(List<StockDeductRequest> items) {

        for (StockDeductRequest req : items) {

            Product product = productRepository.findById(req.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getQuantityAvailable() < req.getQuantity()) {
                throw new RuntimeException("Insufficient stock");
            }

            product.setQuantityAvailable(
                product.getQuantityAvailable() - req.getQuantity()
            );
        }
    }
    
    @Transactional
    public void restoreStock(List<StockDeductRequest> items) {
        for (StockDeductRequest req : items) {
            Product product = productRepository.findById(req.getProductId()).get();
            product.setQuantityAvailable(
                product.getQuantityAvailable() + req.getQuantity()
            );
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public ProductSnapshotDto getProductSnapshot(Integer productId) {

        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));

        if (!"ACTIVE".equals(product.getStatus())) {
            throw new RuntimeException("Product not active");
        }

        return new ProductSnapshotDto(
            product.getProductId(),
            product.getPrice()
        );
    }
    
    @Override
	public ProductStatsResponse getStats() {

	    long total = productRepository.count();
	    long completed = productRepository.countByStatus("ACTIVE");

	    return new ProductStatsResponse(total, completed);
	}


}
