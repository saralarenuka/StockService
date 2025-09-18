package com.api.service.test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.client.RestTemplate;

import com.api.exception.StockNotFoundException;
import com.api.model.Stock;
import com.api.repo.StockRepository;
import com.api.service.StockServiceImpl;

class StockServiceImplTest {

    @InjectMocks
    private StockServiceImpl stockService;

    @Mock
    private StockRepository stockRepository;

    @Mock
    private RestTemplate restTemplate;

    private AutoCloseable closeable;

    private Stock stock;

    @BeforeEach
    void setUp() {
        closeable = MockitoAnnotations.openMocks(this);
        stock = new Stock(1, "NHPC", new BigDecimal("640.50"));
    }

    @Test
    void testGetUserDetailsByStockId() {
        String url = "http://localhost:8080/user/get/1";
        Object expectedResponse = new Object();
        when(restTemplate.getForObject(url, Object.class)).thenReturn(expectedResponse);

        Object result = stockService.getUserDetailsByStockId(1);

        assertThat(result).isEqualTo(expectedResponse);
        verify(restTemplate, times(1)).getForObject(url, Object.class);
    }

    @Test
    void testSaveStockDetails() {
        when(stockRepository.save(stock)).thenReturn(stock);

        Stock saved = stockService.saveStockDetails(stock);

        assertThat(saved).isNotNull();
        assertThat(saved.getName()).isEqualTo("NHPC");
        verify(stockRepository, times(1)).save(stock);
    }

    @Test
    void testGetOneStock_Success() {
        when(stockRepository.findById(1)).thenReturn(Optional.of(stock));

        Stock found = stockService.getOneStock(1);

        assertThat(found).isEqualTo(stock);
        verify(stockRepository, times(1)).findById(1);
    }

    @Test
    void testGetOneStock_NotFound() {
        when(stockRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(StockNotFoundException.class, () -> stockService.getOneStock(1));

        verify(stockRepository, times(1)).findById(1);
    }

    @Test
    void testGetStockDetails() {
        List<Stock> stocks = Arrays.asList(stock, new Stock(2, "TCS", new BigDecimal("3200.00")));
        when(stockRepository.findAll()).thenReturn(stocks);

        List<Stock> result = stockService.getStockDetails();

        assertThat(result).hasSize(2);
        verify(stockRepository, times(1)).findAll();
    }

    @Test
    void testDeleteOneStock() {
        doNothing().when(stockRepository).deleteById(1);

        stockService.deleteOneStock(1);

        verify(stockRepository, times(1)).deleteById(1);
    }

    @Test
    void testDeleteAllStockDetails() {
        doNothing().when(stockRepository).deleteAll();

        stockService.deleteAllStockDetails();

        verify(stockRepository, times(1)).deleteAll();
    }

    @Test
    void testUpdateStockDetails_Success() {
        Stock updatedStock = new Stock(1, "INFY", new BigDecimal("1500.00"));
        when(stockRepository.findById(1)).thenReturn(Optional.of(stock));
        when(stockRepository.save(any(Stock.class))).thenReturn(updatedStock);

        stockService.updateStockDetails(updatedStock);

        verify(stockRepository, times(1)).findById(1);
        verify(stockRepository, times(1)).save(any(Stock.class));
        assertThat(stock.getName()).isEqualTo("INFY");
    }

    @Test
    void testUpdateStockDetails_NotFound() {
        Stock updatedStock = new Stock(99, "WIPRO", new BigDecimal("600.00"));
        when(stockRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(StockNotFoundException.class, () -> stockService.updateStockDetails(updatedStock));

        verify(stockRepository, times(1)).findById(99);
        verify(stockRepository, never()).save(any(Stock.class));
    }
}