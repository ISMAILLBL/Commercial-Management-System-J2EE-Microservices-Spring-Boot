package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ProduitDTO;
import com.example.demo.service.ProduitService;

@RestController
@RequestMapping("/produits")
@CrossOrigin("*")
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping("/all")
    public List<ProduitDTO> getAllProduits() {
        return produitService.getAllProduits();
    }
}
