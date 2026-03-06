package cop.microservices.order_service.Exception;

public class CartEmptyException extends RuntimeException {
    public CartEmptyException(Integer customerId) {
        super("Cart is empty for customer " + customerId);
    }
}
