package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.*;

public interface ProduitStockRepository extends JpaRepository<Produits_Stock, Long> {
	Produits_Stock findByCodePdt(Long codePdt);

}
