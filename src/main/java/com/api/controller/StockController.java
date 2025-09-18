package com.api.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.dto.StockDto;
import com.api.model.Stock;
import com.api.repo.StockRepository;
import com.api.service.StockService;

import io.swagger.v3.oas.annotations.Operation;
@RestController 
@EnableMethodSecurity
@RequestMapping("/stock") 
public class StockController { 
	private static final Logger logger = LoggerFactory.getLogger(StockController.class); 
	@Autowired 
	private StockService service; 
	
	@Autowired 
	private StockRepository repo; 
	
	@PostMapping("/addStock") 
	@PreAuthorize("hasRole('ADMIN')")
	@Operation(summary = "Adding new the stock details ")
	public ResponseEntity<Stock> addingStocks(@RequestBody Stock stock) { 
		logger.info("Request received to add stock : {}", stock); 
		Stock savedStocks = service.saveStockDetails(stock); 
		logger.info("User added successfully with ID: {}", savedStocks.getsId()); 
		return ResponseEntity.status(HttpStatus.CREATED).body(savedStocks); 
		} 
	
	@GetMapping("/getById/{sid}") 
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@Operation(summary = "Fecting one the stock details ")
	public ResponseEntity<StockDto> fetchStockDetails(@PathVariable("sid") Integer sid) {
		logger.info("Request received to fetch user with ID: {}", sid); 
		Stock stock = service.getOneStock(sid); 
		System.out.println("Stock fected with ID "+sid+" succesfully");
		logger.info("Stock fetched successfully: {}", stock); 
		StockDto dto = new StockDto(stock.getsId(),stock.getName(),stock.getPrice()); return ResponseEntity.ok(dto);
		} 
	
	@GetMapping("/getAllStocks") 
	 @Operation(summary = "Fecting all the stock details ")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public ResponseEntity<List<Stock>> fetchAllStockDetails(){ 
		logger.info("Request received to fetch all stocks");
		List<Stock> stocks = service.getStockDetails(); 
		String msg = "Fected all Stocks succesfully"; 
		logger.debug("Number of users fetched: {}", stocks.size()); 
		return ResponseEntity.ok(stocks);
		} 
	
	@PutMapping("/updateStock") 
	@PreAuthorize("hasRole('ADMIN')")
	 @Operation(summary = "Updating the stock details ")
	public ResponseEntity<String> updateStockDetails(@RequestBody Stock stock) { 
		logger.info("Request received to update stock: {}", stock); 
		service.updateStockDetails(stock); 
		logger.info("Stock updated successfully with ID: {}", stock.getsId());
		return ResponseEntity.ok("Stock updated successfully.");
		} 
	
	@DeleteMapping("/delete/{sid}") 
	@PreAuthorize("hasRole('ADMIN')")
	 @Operation(summary = "Deleting all the stock details based on StockID")
	public ResponseEntity<String> deleteOneStock(@PathVariable("sid") Integer sid){
		logger.info("Request received to delete Stock with ID: {}", sid); 
		service.deleteOneStock(sid); 
		String msg = "Stock with "+sid+" deleted succesfully"; 
		logger.info("Stock deleted successfully with ID: {}", sid); 
		return ResponseEntity.status(HttpStatus.OK).body(msg); 
		} 
	
	@DeleteMapping("/deleteAll") 
	@PreAuthorize("hasRole('ADMIN')")
	 @Operation(summary = "Deleting all the stock details ")
	public ResponseEntity<String> deleteAllStocks() { 
		logger.warn("Request received to delete all users"); 
		service.deleteAllStockDetails(); 
		String msg = "All records deleted successfully.."; 
		logger.info("All users deleted successfully"); 
		return ResponseEntity.ok(msg); 
		}
	
	@GetMapping("/getUser/{uid}")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	 @Operation(summary = "Fetching User details Based on userID")
	public Object fetchUserDetailByStockId(@PathVariable Integer uid) {
		return service.getUserDetailsByStockId(uid);
	}
}
