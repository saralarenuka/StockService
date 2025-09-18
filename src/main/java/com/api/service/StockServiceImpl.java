package com.api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.api.dto.StockDto;
import com.api.exception.StockNotFoundException;
import com.api.model.Stock;
import com.api.repo.StockRepository;

@Service
public class StockServiceImpl implements StockService {

	private static final Logger logger = LoggerFactory.getLogger(StockServiceImpl.class);
	
	@Autowired
	private StockRepository repo;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Override
    public Object getUserDetailsByStockId(Integer uid) {
        String url = "http://localhost:8080/user/get/" + uid;
        return restTemplate.getForObject(url, Object.class);     
    }
	
	@Override
	public Stock saveStockDetails(Stock stock) {
		logger.info("Saving stock : {}", stock);
		Stock savedUser = repo.save(stock);
		 logger.info("User saved successfully with ID: {}", savedUser.getsId());
		 return savedUser;
	}

	@Override
	public Stock getOneStock(Integer id) {
		  logger.info("Fetching Stock with ID: {}", id);
			return repo.findById(id).orElseThrow(() -> {
	                logger.error("Stock with ID {} not found", id);
	                return new StockNotFoundException("Stock with ID " + id + " not found in Database");
	            });
 }

	@Override
	public List<Stock> getStockDetails() {
		logger.info("Fetching all users from database");
		List<Stock> stocks = repo.findAll();
        logger.debug("Number of users fetched: {}", stocks.size());
        return stocks;
	}

	@Override
	public void deleteOneStock(Integer id) {
		 logger.info("Deleting Stock with ID: {}", id);
	        repo.deleteById(id);
	        logger.info("Stock deleted successfully with ID: {}", id);
	}

	@Override
	public void deleteAllStockDetails() {
		 logger.warn("Deleting all Stock records!!");
	        repo.deleteAll();
	        logger.info("All Stocks deleted successfully");
	}

	@Override
	public void updateStockDetails(Stock stock) {
		 logger.info("Updating stock with ID: {}", stock.getsId());
		Stock stockExists = repo.findById(stock.getsId()).orElseThrow(() -> {
            logger.error("Stock with ID {} not found", stock.getsId());
            return new StockNotFoundException("Stock with ID " + stock.getsId() + " not found in Database");
        });
		stockExists.setName(stock.getName());
		stockExists.setPrice(stock.getPrice());
		 repo.save(stockExists);
	}

}
