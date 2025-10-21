package com.azienda.springIOC.model;

public class ContoCorrente {
	private Integer id;
	private String numero;
	private Banca banca;
	
	public ContoCorrente(Integer id, String numero, Banca banca) {
		this.id = id;
		this.numero = numero;
		this.banca = banca;
	}

	public Integer getId() {
		return id;
	}

	public String getNumero() {
		return numero;
	}

	public Banca getBanca() {
		return banca;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public void setNumero(String numero) {
		this.numero = numero;
	}

	public void setBanca(Banca banca) {
		this.banca = banca;
	}

	@Override
	public String toString() {
		return "ContoCorrente [id=" + id + ", numero=" + numero + ", banca=" + banca + "]";
	}
}
