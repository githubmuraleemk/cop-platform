package cop.microservices.order_service.Exception;

public class CustomerNotActiveException extends RuntimeException {
    public CustomerNotActiveException(Integer customerId) {
        super("Customer " + customerId + " is not active");
    }
}