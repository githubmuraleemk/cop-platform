package cop.microservices.order_service.Exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ApiErrorResponse> handleInsufficientStock(
            InsufficientStockException ex,
            HttpServletRequest request) {

        /*ApiErrorResponse response = ApiErrorResponse.builder()
                .errorCode("INSUFFICIENT_STOCK")
                .message(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .path(request.getRequestURI())
                .build();*/
        
        ApiErrorResponse response = new ApiErrorResponse();
    	response.setErrorCode("INSUFFICIENT_STOCK");
    	response.setMessage(ex.getMessage());
    	response.setTimestamp(LocalDateTime.now());
    	response.setPath(request.getRequestURI());

        //return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    	return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        
    }

    @ExceptionHandler(OrderPlacementException.class)
    public ResponseEntity<ApiErrorResponse> handleOrderPlacement(
            OrderPlacementException ex,
            HttpServletRequest request) {

        /*ApiErrorResponse response = ApiErrorResponse.builder()
                .errorCode("ORDER_FAILED")
                .message(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .path(request.getRequestURI())
                .build();*/
    	
    	ApiErrorResponse response = new ApiErrorResponse();
    	response.setErrorCode("ORDER_FAILED");
    	response.setMessage(ex.getMessage());
    	response.setTimestamp(LocalDateTime.now());
    	response.setPath(request.getRequestURI());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
    
    @ExceptionHandler(CustomerNotActiveException.class)
    public ResponseEntity<ApiErrorResponse> handleCustomerNotActive(
            CustomerNotActiveException ex,
            HttpServletRequest request) {

        ApiErrorResponse response = new ApiErrorResponse();
        response.setErrorCode("CUSTOMER_NOT_ACTIVE");
        response.setMessage(ex.getMessage());
        response.setPath(request.getRequestURI());
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    @ExceptionHandler(CartEmptyException.class)
    public ResponseEntity<ApiErrorResponse> handleCartEmpty(
            CartEmptyException ex,
            HttpServletRequest request) {

        ApiErrorResponse response = new ApiErrorResponse();
        response.setErrorCode("CART_EMPTY");
        response.setMessage(ex.getMessage());
        response.setPath(request.getRequestURI());
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGeneric(
            Exception ex,
            HttpServletRequest request) {

        /*ApiErrorResponse response = ApiErrorResponse.builder()
                .errorCode("INTERNAL_ERROR")
                .message("Unexpected error occurred")
                .timestamp(LocalDateTime.now())
                .path(request.getRequestURI())
                .build();*/
    	ApiErrorResponse response = new ApiErrorResponse();
    	//response.setErrorCode("INSUFFICIENT_STOCK");
    	//response.setMessage(ex.getMessage());
    	response.setErrorCode("INTERNAL_ERROR");
    	response.setMessage("Unexpected error occurred");
    	response.setTimestamp(LocalDateTime.now());
    	response.setPath(request.getRequestURI());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
