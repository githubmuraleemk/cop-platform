package cop.microservices.customer_service.service.impl;

import cop.microservices.customer_service.dto.CustomerRequestDto;
import cop.microservices.customer_service.dto.CustomerResponseDto;
import cop.microservices.customer_service.dto.CustomerSnapshotDto;
import cop.microservices.customer_service.dto.CustomerStatsResponse;
import cop.microservices.customer_service.entity.Customer;
import cop.microservices.customer_service.repository.CustomerRepository;
import cop.microservices.customer_service.service.CustomerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponseDto createCustomer(CustomerRequestDto request) {

        customerRepository.findByEmail(request.getEmail())
                .ifPresent(c -> {
                    throw new RuntimeException("Email already exists");
                });

        Customer customer = mapToEntity(request);
        Customer saved = customerRepository.save(customer);
        return mapToResponse(saved);
    }

    @Override
    public CustomerResponseDto getCustomerById(Integer customerId) {
        return customerRepository.findById(customerId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Override
    public CustomerResponseDto getCustomerByAuthUserId(Integer authUserId) {
        return customerRepository.findByAuthUserId(authUserId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Override
    public List<CustomerResponseDto> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CustomerResponseDto updateCustomer(Integer customerId, CustomerRequestDto request) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setAddress(request.getAddress());
        customer.setContactNumber(request.getContactNumber());

        return mapToResponse(customerRepository.save(customer));
    }

    @Override
    public String deactivateCustomer(Integer customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setStatus("INACTIVE");
        customerRepository.save(customer);

        return "Customer deactivated successfully";
    }

    // 🔹 Mapping helpers

    private Customer mapToEntity(CustomerRequestDto dto) {
        Customer c = new Customer();
        c.setAuthUserId(dto.getAuthUserId());
        c.setFirstName(dto.getFirstName());
        c.setLastName(dto.getLastName());
        c.setEmail(dto.getEmail());
        c.setAddress(dto.getAddress());
        c.setContactNumber(dto.getContactNumber());
        c.setStatus("ACTIVE");
        return c;
    }

    private CustomerResponseDto mapToResponse(Customer c) {
        CustomerResponseDto dto = new CustomerResponseDto();
        dto.setCustomerId(c.getCustomerId());
        dto.setAuthUserId(c.getAuthUserId());
        dto.setFirstName(c.getFirstName());
        dto.setLastName(c.getLastName());
        dto.setEmail(c.getEmail());
        dto.setAddress(c.getAddress());
        dto.setContactNumber(c.getContactNumber());
        dto.setStatus(c.getStatus());
        return dto;
    }
    
    private CustomerSnapshotDto mapToSnapshot(Customer c) {
    	CustomerSnapshotDto dto = new CustomerSnapshotDto();
    	dto.setCustomerId(c.getCustomerId());
        dto.setAuthUserId(c.getAuthUserId());
        dto.setStatus(c.getStatus());       
        
        return dto;
    }
    
    @Override
    @Transactional(readOnly = true)
    public CustomerSnapshotDto getSnapshotByAuthUserId(Integer authUserId) {

        Customer customer = customerRepository.findByAuthUserId(authUserId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        return mapToSnapshot(customer);
    }
    
    @Override
    public CustomerStatsResponse getStats() {

        long total = customerRepository.count();
        long active = customerRepository.countByStatus("ACTIVE");

        return new CustomerStatsResponse(total, active);
    }
    
}

