package model;

import java.util.Date;

public class Estacao {
	private int id;
	private String nome;
	private double oxigenio;
	private Date lancamento;
	private User user;
	
	
	public Estacao() {}
	
	public Estacao(int id) {
		this.id = id;
	}
	
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Date getLancamento() {
		return lancamento;
	}
	public void setLancamento(Date lancamento) {
		this.lancamento = lancamento;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getId() {
		return id;
	}

	public double getOxigenio() {
		return oxigenio;
	}

	public void setOxigenio(double oxigenio) {
		this.oxigenio = oxigenio;
	}
	
	
}
