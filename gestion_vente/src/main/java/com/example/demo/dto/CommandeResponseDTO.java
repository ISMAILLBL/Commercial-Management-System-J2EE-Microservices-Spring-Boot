package com.example.demo.dto;

import java.time.LocalDate;

public class CommandeResponseDTO {
	private Long codeCmd;
    private String client;
    private Long codePdt;
    private Long qteCmd;
    private LocalDate dateCmd;
    private String message;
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
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
	
	
	
	

}
