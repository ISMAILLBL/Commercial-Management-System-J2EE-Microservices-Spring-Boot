package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.*;
import com.example.demo.repository.ProduitPrixRepository;
import com.example.demo.repository.TousCommandesRepository;

@RestController
@RequestMapping("/commercial")
public class CommercialRestController {
	
	@Autowired
	private ProduitPrixRepository produitRepo;
	
	@Autowired
	private TousCommandesRepository commandesRepo;
	
	@GetMapping("/produits/all")
	public List<Produits_Prix> getAllProduits() {
		return produitRepo.findAll();
	}
	
	@PostMapping("/commandes/add")
	public Tous_commandes addCommande(@RequestBody Tous_commandes cmd) {
		return commandesRepo.save(cmd);
	}

}
