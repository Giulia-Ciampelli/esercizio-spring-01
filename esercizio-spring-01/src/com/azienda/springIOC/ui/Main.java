package com.azienda.springIOC.ui;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.azienda.springIOC.conf.SpringConfiguration;
import com.azienda.springIOC.model.ContoCorrente;

public class Main {

	public static void main(String[] args) {

		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfiguration.class)) {
			ContoCorrente c1 = context.getBean("conto1", ContoCorrente.class);
			System.out.println(c1);
			ContoCorrente c2 = context.getBean("conto2", ContoCorrente.class);
			System.out.println(c2);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
