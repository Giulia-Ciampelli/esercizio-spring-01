package com.azienda.springIOC.model;

public class Banca {
	private Integer id;
	private String nome;
	private Indirizzo indirizzo;
	
	public Banca() {
		super();
	}

	public Banca(Integer id, String nome, Indirizzo indirizzo) {
		this.id = id;
		this.nome = nome;
		this.indirizzo = indirizzo;
	}

	public Integer getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public Indirizzo getIndirizzo() {
		return indirizzo;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setIndirizzo(Indirizzo indirizzo) {
		this.indirizzo = indirizzo;
	}

	@Override
	public String toString() {
		return "Banca [id=" + id + ", nome=" + nome + ", indirizzo=" + indirizzo + "]";
	}
}
