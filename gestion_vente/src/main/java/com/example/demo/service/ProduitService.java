package com.example.demo.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.client.CommercialClient;
import com.example.demo.client.StockClient;
import com.example.demo.dto.*;

@Service
public class ProduitService {

    private final CommercialClient commercialClient;
    private final StockClient stockClient;

    public ProduitService(CommercialClient commercialClient,
                          StockClient stockClient) {
        this.commercialClient = commercialClient;
        this.stockClient = stockClient;
    }

    public List<ProduitDTO> getAllProduits() {

        List<ProduitPrixDTO> produits = commercialClient.getAllProduits();
        List<StockDTO> stocks = stockClient.getAllStock();

        // Map codePdt → qteStock
        Map<Long, Long> stockMap = stocks.stream()
                .collect(Collectors.toMap(
                        StockDTO::getCodePdt,
                        StockDTO::getQtePdt
                ));

        // Fusion
        return produits.stream().map(p -> {
            ProduitDTO dto = new ProduitDTO();
            dto.setCodePdt(p.getCodePdt());
            dto.setNomPdt(p.getNomPdt());
            dto.setDescPdt(p.getDescPdt());
            dto.setPrixPdt(p.getPrixPdt());
            dto.setQteStock(stockMap.getOrDefault(p.getCodePdt(), 0L));
            return dto;
        }).toList();
    }
}
