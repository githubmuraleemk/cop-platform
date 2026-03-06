/*
package cop.microservices.cop_auth_service.exception;


import java.util.Map;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<Map<String, String>> handleInvalidCredentials(
            InvalidCredentialsException ex) {

        return ResponseEntity.status(HttpStatus.SC_UNAUTHORIZED)
                .body(Map.of("error", ex.getMessage()));
    }
}
*/

package cop.microservices.cop_auth_service.exception;

import io.jsonwebtoken.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidCredentials(
            InvalidCredentialsException ex) {
        
        return new ResponseEntity<>(
                new ApiErrorResponse(
                        HttpStatus.UNAUTHORIZED.value(),
                        "Invalid login credentials"
                ),
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<ApiErrorResponse> handleExpiredJwt(ExpiredJwtException ex) {
        return new ResponseEntity<>(
                new ApiErrorResponse(
                        HttpStatus.UNAUTHORIZED.value(),
                        "JWT token has expired"
                ),
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<ApiErrorResponse> handleMalformedJwt(MalformedJwtException ex) {
        return new ResponseEntity<>(
                new ApiErrorResponse(
                        HttpStatus.UNAUTHORIZED.value(),
                        "Invalid JWT token format"
                ),
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<ApiErrorResponse> handleSignatureException(SignatureException ex) {
        return new ResponseEntity<>(
                new ApiErrorResponse(
                        HttpStatus.UNAUTHORIZED.value(),
                        "JWT signature validation failed"
                ),
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(UnsupportedJwtException.class)
    public ResponseEntity<ApiErrorResponse> handleUnsupportedJwt(UnsupportedJwtException ex) {
        return new ResponseEntity<>(
                new ApiErrorResponse(
                        HttpStatus.UNAUTHORIZED.value(),
                        "Unsupported JWT token"
                ),
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> handleIllegalArgument(IllegalArgumentException ex) {
        return new ResponseEntity<>(
                new ApiErrorResponse(
                        HttpStatus.UNAUTHORIZED.value(),
                        "JWT token is missing or invalid"
                ),
                HttpStatus.UNAUTHORIZED
        );
    }
}


