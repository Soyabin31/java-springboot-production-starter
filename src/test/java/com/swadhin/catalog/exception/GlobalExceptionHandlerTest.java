package com.swadhin.catalog.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void shouldHandleResourceNotFound() {
        HttpServletRequest request = request("/api/products/123");
        ResourceNotFoundException exception =
                new ResourceNotFoundException("Product with id 123 not found");

        ResponseEntity<ApiError> response =
                handler.handleNotFound(exception, request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());

        ApiError body = response.getBody();
        assertNotNull(body);
        assertEquals(404, body.status());
        assertEquals("Not Found", body.error());
        assertEquals("PRODUCT_NOT_FOUND", body.code());
        assertEquals("Product with id 123 not found", body.message());
        assertEquals("/api/products/123", body.path());
        assertEquals(Map.of(), body.validationErrors());
        assertNotNull(body.timestamp());
    }

    @Test
    void shouldHandleBadCredentials() {
        HttpServletRequest request = request("/api/auth/login");

        ResponseEntity<ApiError> response =
                handler.handleBadCredentials(
                        new BadCredentialsException("Invalid credentials"),
                        request
                );

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());

        ApiError body = response.getBody();
        assertNotNull(body);
        assertEquals(401, body.status());
        assertEquals("Unauthorized", body.error());
        assertEquals("INVALID_CREDENTIALS", body.code());
        assertEquals("Invalid username or password", body.message());
        assertEquals("/api/auth/login", body.path());
        assertEquals(Map.of(), body.validationErrors());
    }

    @Test
    void shouldHandleIllegalArgument() {
        HttpServletRequest request = request("/api/products");

        ResponseEntity<ApiError> response =
                handler.handleIllegalArgument(
                        new IllegalArgumentException("Invalid product price"),
                        request
                );

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        ApiError body = response.getBody();
        assertNotNull(body);
        assertEquals(400, body.status());
        assertEquals("Bad Request", body.error());
        assertEquals("INVALID_ARGUMENT", body.code());
        assertEquals("Invalid product price", body.message());
        assertEquals("/api/products", body.path());
        assertEquals(Map.of(), body.validationErrors());
    }

    @Test
    void shouldHandleUnexpectedException() {
        HttpServletRequest request = request("/api/products");

        ResponseEntity<ApiError> response =
                handler.handleUnexpectedException(
                        new RuntimeException("Database connection failed"),
                        request
                );

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());

        ApiError body = response.getBody();
        assertNotNull(body);
        assertEquals(500, body.status());
        assertEquals("Internal Server Error", body.error());
        assertEquals("INTERNAL_ERROR", body.code());
        assertEquals("An unexpected error occurred", body.message());
        assertEquals("/api/products", body.path());
        assertEquals(Map.of(), body.validationErrors());
    }

    private HttpServletRequest request(String uri) {
        HttpServletRequest request =
                org.mockito.Mockito.mock(HttpServletRequest.class);

        org.mockito.Mockito.when(request.getRequestURI())
                .thenReturn(uri);

        return request;
    }
}