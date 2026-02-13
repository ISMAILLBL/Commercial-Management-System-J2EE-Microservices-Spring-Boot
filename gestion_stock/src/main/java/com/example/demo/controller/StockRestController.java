package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.service.StockService;
import com.example.demo.entity.*;

@RestController
@RequestMapping("/stock")
@CrossOrigin("*")
public class StockRestController {
	
	private final StockService stockService;

	public StockRestController(StockService stockService) {
		super();
		this.stockService = stockService;
	}
	
	@GetMapping("/all")
	public List<Produits_Stock> getAllStock() {
		return stockService.getAllStock();
	}
	
	@PutMapping("/update/{codePdt}/{qteCmd}")
	public String updateStock(@PathVariable Long codePdt, @PathVariable Long qteCmd) {
		
		Produits_Stock updated = stockService.updateStock(codePdt, qteCmd);
		
		if (updated == null) {
			return "Produit Introuvable";
		}
		
		return "Stock mis à jour avec succès.";
	}

	
}
