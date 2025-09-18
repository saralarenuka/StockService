package com.api.service;

import java.util.List;

import com.api.dto.StockDto;
import com.api.model.Stock;

public interface StockService {

	public Stock saveStockDetails(Stock stock) ;
	public Stock getOneStock(Integer id);
	public List<Stock> getStockDetails();
	public void deleteOneStock(Integer id);
	public void deleteAllStockDetails();
	public void updateStockDetails(Stock stock);
    public Object getUserDetailsByStockId(Integer sid);
}
