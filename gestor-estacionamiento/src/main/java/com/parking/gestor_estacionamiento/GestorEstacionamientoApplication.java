package com.parking.gestor_estacionamiento;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.context.annotation.Bean;

import com.parking.servlets.AgregarConductorServlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

@SpringBootApplication
public class GestorEstacionamientoApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestorEstacionamientoApplication.class, args);
	}

	@Bean
    public ServletContextInitializer servletInitializer() {
        return new ServletContextInitializer() {
            @Override
            public void onStartup(ServletContext servletContext) throws ServletException {
                // Registrar el servlet de agregar conductor
                ServletRegistration.Dynamic agregarConductorServlet = servletContext.addServlet("AgregarConductorServlet", new AgregarConductorServlet());
                agregarConductorServlet.addMapping("/WEB-INF/views/agregarConductor.jsp");
            }
        };
    }

}
