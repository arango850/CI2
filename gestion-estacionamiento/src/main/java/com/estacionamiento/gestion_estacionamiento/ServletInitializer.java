package com.estacionamiento.gestion_estacionamiento;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.XmlWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class ServletInitializer implements WebApplicationInitializer{

	@Override
	public void onStartup(ServletContext servletContext) throws  ServletException {
			XmlWebApplicationContext context = new XmlWebApplicationContext();
			context.setConfigLocation("/WEB-INF/applicationContext.xml");

		ServletRegistration.Dynamic registration = servletContext.addServlet("dispatcher", new DispatcherServlet(context));
		if (registration == null) {
			throw new ServletException("Error al registrar DispatcherServlet");
		}

        registration.setLoadOnStartup(1);
        registration.addMapping("/");
			
	}
}
