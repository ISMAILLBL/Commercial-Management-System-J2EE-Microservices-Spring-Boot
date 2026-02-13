package com.example.demo.client;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.StockDTO;

@Component
public class StockClient {
	private final RestTemplate restTemplate = new RestTemplate();
	private final String STOCK_URL = "http://localhost:8081/stock";
	
	public List<StockDTO> getAllStock() {
		
		StockDTO[] response = restTemplate.getForObject(
				STOCK_URL + "/all",
				StockDTO[].class
		);
		
		return Arrays.asList(response);
	}
	
	public void updateStock(Long codePdt, Long qteCmd) {
		
		restTemplate.put(
				STOCK_URL + "/update/" + codePdt + "/" + qteCmd,
				null
		);
	}
}
