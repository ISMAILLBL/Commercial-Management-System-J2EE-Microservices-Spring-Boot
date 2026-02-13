package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.*;

import com.example.demo.entity.*;
import com.example.demo.repository.*;

@Service
public class StockService {

    private final ProduitStockRepository produitStockRepository;

    public StockService(ProduitStockRepository produitStockRepository) {
        this.produitStockRepository = produitStockRepository;
    }

    public List<Produits_Stock> getAllStock() {
        return produitStockRepository.findAll();
    }

    public Produits_Stock updateStock(Long codePdt, Long qteCmd) {
        Produits_Stock p = produitStockRepository.findByCodePdt(codePdt);
        if (p == null) return null;

        p.setQtePdt(p.getQtePdt() - qteCmd);

        return produitStockRepository.save(p);
    }
}
