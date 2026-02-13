package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class Produits_Stock {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long CodeStock;
	private Long codePdt;
	private Long qtePdt;
	
	public Produits_Stock() {
		super();
	}
	
	public Produits_Stock(Long codePdt, Long qtePdt) {
		super();
		this.codePdt = codePdt;
		this.qtePdt = qtePdt;
	}
	public Long getCodeStock() {
		return CodeStock;
	}
	public void setCodeStock(Long codeStock) {
		CodeStock = codeStock;
	}
	public Long getCodePdt() {
		return codePdt;
	}
	public void setCodePdt(Long codePdt) {
		this.codePdt = codePdt;
	}
	public Long getQtePdt() {
		return qtePdt;
	}
	public void setQtePdt(Long qtePdt) {
		this.qtePdt = qtePdt;
	}
	
	

}
