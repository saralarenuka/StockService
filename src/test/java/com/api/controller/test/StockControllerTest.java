package com.api.controller.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import com.api.controller.StockController;
import com.api.dto.StockDto;
import com.api.model.Stock;
import com.api.repo.StockRepository;
import com.api.service.StockService;

class StockControllerTest {

    @InjectMocks
    private StockController controller;

    @Mock
    private StockService service;

    @Mock
    private StockRepository repo;

    private Stock sampleStock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        sampleStock = new Stock();
        sampleStock.setsId(101);
        sampleStock.setName("NHPC");
        sampleStock.setPrice(BigDecimal.valueOf(640.06));
    }

    @Test
    void testAddingStocks() {
        when(service.saveStockDetails(sampleStock)).thenReturn(sampleStock);

        ResponseEntity<Stock> response = controller.addingStocks(sampleStock);

        assertEquals(201, response.getStatusCodeValue());
        assertEquals(sampleStock, response.getBody());
        verify(service, times(1)).saveStockDetails(sampleStock);
    }

    @Test
    void testFetchStockDetails() {
        when(service.getOneStock(101)).thenReturn(sampleStock);

        ResponseEntity<StockDto> response = controller.fetchStockDetails(101);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("NHPC", response.getBody().getName());
        verify(service, times(1)).getOneStock(101);
    }

    @Test
    void testFetchAllStockDetails() {
        when(service.getStockDetails()).thenReturn(Arrays.asList(sampleStock));

        ResponseEntity<List<Stock>> response = controller.fetchAllStockDetails();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        verify(service, times(1)).getStockDetails();
    }

    @Test
    void testUpdateStockDetails() {
        doNothing().when(service).updateStockDetails(sampleStock);

        ResponseEntity<String> response = controller.updateStockDetails(sampleStock);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Stock updated successfully.", response.getBody());
        verify(service, times(1)).updateStockDetails(sampleStock);
    }

    @Test
    void testDeleteOneStock() {
        doNothing().when(service).deleteOneStock(101);

        ResponseEntity<String> response = controller.deleteOneStock(101);

        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.getBody().contains("101"));
        verify(service, times(1)).deleteOneStock(101);
    }

    @Test
    void testDeleteAllStocks() {
        doNothing().when(service).deleteAllStockDetails();

        ResponseEntity<String> response = controller.deleteAllStocks();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("All records deleted successfully..", response.getBody());
        verify(service, times(1)).deleteAllStockDetails();
    }

    @Test
    void testFetchUserDetailByStockId() {
        Object expected = "User Details";
        when(service.getUserDetailsByStockId(50)).thenReturn(expected);

        Object response = controller.fetchUserDetailByStockId(50);

        assertEquals(expected, response);
        verify(service, times(1)).getUserDetailsByStockId(50);
    }
}
