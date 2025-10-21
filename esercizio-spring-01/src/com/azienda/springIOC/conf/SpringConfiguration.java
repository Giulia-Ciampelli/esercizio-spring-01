package com.azienda.springIOC.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.azienda.springIOC.model.Banca;
import com.azienda.springIOC.model.ContoCorrente;
import com.azienda.springIOC.model.Indirizzo;

@Configuration
public class SpringConfiguration {

	@Bean
	public Indirizzo indirizzo1() {
		return new Indirizzo(1, "Firenze", "Garibaldi", 42);
	}
	
	@Bean
	public Banca banca1() {
		return new Banca(1, "Banco Intesa", indirizzo1());
	}
	
	@Bean
	public Banca banca2() {
		Banca b = new Banca();
		b.setId(2);
		b.setNome("BPER");
		b.setIndirizzo(indirizzo1());
		return b;
	}
	
	@Bean
	public ContoCorrente conto1() {
		return new ContoCorrente(1, "AAA101BBB", banca1());
	}
	
	@Bean
	public ContoCorrente conto2() {
		return new ContoCorrente(2, "CCC202DDD", banca2());
	}
}
