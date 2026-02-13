package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class Produits_Prix {
	

	@Id
	private Long codePdt;
	@Column(length = 20)
	private String nomPdt;
	@Column(length = 200)
	private String descPdt;
	@Column(length = 11)
	private Long prixPdt;
	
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
	public String getDescPdt() {
		return descPdt;
	}
	public void setDescPdt(String descPdt) {
		this.descPdt = descPdt;
	}
	public Long getPrixPdt() {
		return prixPdt;
	}
	public void setPrixPdt(Long prixPdt) {
		this.prixPdt = prixPdt;
	}
	
	
}
