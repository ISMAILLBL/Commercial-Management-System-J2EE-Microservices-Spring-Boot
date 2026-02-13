package com.example.demo.entity;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
public class Tous_commandes {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long codeTousCmd;
	private Long codeCmd;
	@Column(length = 20)
	private String client;
	private Long codePdt;
	private Long qteCmd;
	private LocalDate dateCmd;

	public Long getCodeTousCmd() {
		return codeTousCmd;
	}
	public void setCodeTousCmd(Long codeTousCmd) {
		this.codeTousCmd = codeTousCmd;
	}
	public Long getCodeCmd() {
		return codeCmd;
	}
	public void setCodeCmd(Long codeCmd) {
		this.codeCmd = codeCmd;
	}
	public String getClient() {
		return client;
	}
	public void setClient(String client) {
		this.client = client;
	}
	public Long getCodePdt() {
		return codePdt;
	}
	public void setCodePdt(Long codePdt) {
		this.codePdt = codePdt;
	}
	public Long getQteCmd() {
		return qteCmd;
	}
	public void setQteCmd(Long qteCmd) {
		this.qteCmd = qteCmd;
	}
	public LocalDate getDateCmd() {
		return dateCmd;
	}
	public void setDateCmd(LocalDate dateCmd) {
		this.dateCmd = dateCmd;
	}
	
	
	
}


