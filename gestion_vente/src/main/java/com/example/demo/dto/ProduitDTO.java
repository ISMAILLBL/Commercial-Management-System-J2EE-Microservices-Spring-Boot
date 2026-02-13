package com.example.demo.dto;

import jakarta.persistence.Column;

public class ProduitDTO {
	private Long codePdt;
	private String nomPdt;
	private String descPdt;
	@Column(length = 11)
	private Long prixPdt;
	private Long qteStock;
	
	public ProduitDTO() {
		super();
	}

	public Long getCodePdt() {
		return codePdt;
	}

	public void setCodePdt(Long codePdt) {
		this.codePdt = codePdt;
	}

	public String getNomPdt() {
		return nomPdt;
	}

	public void setNomPdt(String nomPdt) {
		this.nomPdt = nomPdt;
	}

	public Long getPrixPdt() {
		return prixPdt;
	}

	public void setPrixPdt(Long prixPdt) {
		this.prixPdt = prixPdt;
	}

	public Long getQteStock() {
		return qteStock;
	}

	public void setQteStock(Long qteStock) {
		this.qteStock = qteStock;
	}

	public String getDescPdt() {
		return descPdt;
	}

	public void setDescPdt(String descPdt) {
		this.descPdt = descPdt;
	}
	
	
	
	

}
