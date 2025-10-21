package com.azienda.springIOC.model;

public class Indirizzo {
	private Integer id;
	private String comune;
	private String stradaPiazza;
	private Integer numeroCivico;
	
	public Indirizzo(Integer id, String comune, String stradaPiazza, Integer numeroCivico) {
		this.id = id;
		this.comune = comune;
		this.stradaPiazza = stradaPiazza;
		this.numeroCivico = numeroCivico;
	}

	public Integer getId() {
		return id;
	}


	public String getComune() {
		return comune;
	}

	public String getStradaPiazza() {
		return stradaPiazza;
	}

	public Integer getNumeroCivico() {
		return numeroCivico;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	public void setComune(String comune) {
		this.comune = comune;
	}
	
	public void setStradaPiazza(String stradaPiazza) {
		this.stradaPiazza = stradaPiazza;
	}
	
	public void setNumeroCivico(Integer numeroCivico) {
		this.numeroCivico = numeroCivico;
	}

	@Override
	public String toString() {
		return "Indirizzo [id=" + id + ", comune=" + comune + ", stradaPiazza=" + stradaPiazza + ", numeroCivico="
				+ numeroCivico + "]";
	}
}
