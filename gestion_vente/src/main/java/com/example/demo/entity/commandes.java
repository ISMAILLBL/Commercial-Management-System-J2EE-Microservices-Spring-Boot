package com.example.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class commandes {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long codeCmd;
	@Column(length = 20)
	private String client;
	private Long codePdt;
	private Long qteCmd;
	private LocalDate dateCmd;
	
	public commandes() {
		super();
	}
	public commandes(String client, Long codePdt, Long qteCmd, LocalDate dateCmd) {
		super();
		this.client = client;
		this.codePdt = codePdt;
		this.qteCmd = qteCmd;
		this.dateCmd = dateCmd;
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
