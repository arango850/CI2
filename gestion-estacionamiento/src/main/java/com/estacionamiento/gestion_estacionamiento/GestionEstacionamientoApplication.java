package com.estacionamiento.gestion_estacionamiento;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("classpath:applicationContext.xml")
public class GestionEstacionamientoApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(GestionEstacionamientoApplication.class, args);
	}

}
