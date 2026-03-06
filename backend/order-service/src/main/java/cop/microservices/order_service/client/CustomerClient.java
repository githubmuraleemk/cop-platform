package cop.microservices.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import cop.microservices.order_service.dto.customer.CustomerSnapshotDto;

/*@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerClient {

    @GetMapping("/api/customers/auth/{authUserId}")
    CustomerResponseDto getCustomerByAuthUser(
        @PathVariable Integer authUserId
    );
    
    
}
*/

@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerClient {

    @GetMapping("/api/customers/auth/{authUserId}/snapshot")
    CustomerSnapshotDto getCustomerSnapshot(
        @PathVariable Integer authUserId
    );
}

