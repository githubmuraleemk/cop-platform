package cop.microservices.customer_service.controller;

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

import cop.microservices.customer_service.dto.CustomerRequestDto;
import cop.microservices.customer_service.dto.CustomerResponseDto;
import cop.microservices.customer_service.dto.CustomerSnapshotDto;
import cop.microservices.customer_service.dto.CustomerStatsResponse;
import cop.microservices.customer_service.service.CustomerService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public CustomerResponseDto createCustomer(
            @Valid @RequestBody CustomerRequestDto request) {
        return customerService.createCustomer(request);
    }

    @GetMapping("/{id}")
    public CustomerResponseDto getCustomer(@PathVariable Integer id) {
        return customerService.getCustomerById(id);
    }

    @GetMapping("/auth/{authUserId}")
    public CustomerResponseDto getByAuthUser(@PathVariable Integer authUserId) {
        return customerService.getCustomerByAuthUserId(authUserId);
    }

    @GetMapping
    public List<CustomerResponseDto> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @PutMapping("/{id}")
    public CustomerResponseDto updateCustomer(
            @PathVariable Integer id,
            @Valid @RequestBody CustomerRequestDto request) {
        return customerService.updateCustomer(id, request);
    }

    /*
    @DeleteMapping("/{id}")
    public String deactivateCustomer(@PathVariable Integer id) {
        return customerService.deactivateCustomer(id);
    }
    */
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deactivateCustomer(@PathVariable Integer id) {
        customerService.deactivateCustomer(id);
        return ResponseEntity.ok("Customer deactivated successfully");
    }
    
    @GetMapping("/auth/{authUserId}/snapshot")
    public CustomerSnapshotDto getSnapshot(@PathVariable Integer authUserId) {
        return customerService.getSnapshotByAuthUserId(authUserId);
    }
    
    @GetMapping("/stats")
    public CustomerStatsResponse getStats() {
        return customerService.getStats();
    }
}

