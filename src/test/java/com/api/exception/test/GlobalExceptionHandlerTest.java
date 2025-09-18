package com.api.exception.test;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.api.exception.GlobalExceptionHandler;
import com.api.exception.StockNotFoundException;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler globalExceptionHandler;

    @BeforeEach
    void setUp() {
        globalExceptionHandler = new GlobalExceptionHandler();
    }

    @Test
    void testHandleStockNotFoundException_ReturnsNotFoundStatus() {
        // Arrange
        String errorMessage = "Stock with ID 1 not found in Database";
        StockNotFoundException exception = new StockNotFoundException(errorMessage);

        // Act
        ResponseEntity<String> response = globalExceptionHandler.handleUserNotFound(exception);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isEqualTo(errorMessage);
    }

    @Test
    void testHandleStockNotFoundException_WithDifferentMessage() {
        // Arrange
        String errorMessage = "Custom error: Stock not found!";
        StockNotFoundException exception = new StockNotFoundException(errorMessage);

        // Act
        ResponseEntity<String> response = globalExceptionHandler.handleUserNotFound(exception);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isEqualTo(errorMessage);
    }
}
