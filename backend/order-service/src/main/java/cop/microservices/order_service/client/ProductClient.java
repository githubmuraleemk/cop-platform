package cop.microservices.order_service.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

//import cop.microservices.order_service.dto.product.ProductResponseDto;
import cop.microservices.order_service.dto.product.ProductSnapshotDto;
import cop.microservices.order_service.dto.product.StockDeductRequest;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {

    //@GetMapping("/api/products/{id}")
    //ProductResponseDto getProduct(@PathVariable Integer id);
    
    @GetMapping("/api/products/{id}/snapshot")
    ProductSnapshotDto getProduct(@PathVariable Integer id);
    
    @PostMapping("/api/products/stock/deduct")
    void deductStock(@RequestBody List<StockDeductRequest> request);
    
    @PostMapping("/api/products/stock/restore")
    void restoreStock(@RequestBody List<StockDeductRequest> requests);

}

