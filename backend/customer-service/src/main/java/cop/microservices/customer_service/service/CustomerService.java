package cop.microservices.customer_service.service;

import cop.microservices.customer_service.dto.CustomerRequestDto;
import cop.microservices.customer_service.dto.CustomerResponseDto;
import cop.microservices.customer_service.dto.CustomerSnapshotDto;
import cop.microservices.customer_service.dto.CustomerStatsResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponseDto createCustomer(CustomerRequestDto request);

    CustomerResponseDto getCustomerById(Integer customerId);

    CustomerResponseDto getCustomerByAuthUserId(Integer authUserId);

    List<CustomerResponseDto> getAllCustomers();

    CustomerResponseDto updateCustomer(Integer customerId, CustomerRequestDto request);

    String deactivateCustomer(Integer customerId);
    
    CustomerSnapshotDto getSnapshotByAuthUserId(Integer authUserId);
    
    CustomerStatsResponse getStats();
}

