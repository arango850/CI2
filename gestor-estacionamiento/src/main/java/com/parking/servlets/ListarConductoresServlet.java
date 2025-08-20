package com.parking.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import com.parking.model.Conductor;
import com.parking.model.Vehiculo;
import com.parking.service.ConductorService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/listarConductores")
public class ListarConductoresServlet extends HttpServlet {
    @Autowired
    private ConductorService conductorService;

    @Override
    public void init() throws ServletException {
        super.init();
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        List<Conductor> conductores = conductorService.getAllConductores();
        
        out.println("<html><body>");
        out.println("<h2>Listado de Conductores y sus Vehículos</h2>");
        out.println("<ul>");
        
        for (Conductor conductor : conductores) {
            out.println("<li><strong>" + conductor.getNombre() + "</strong> - " + conductor.getNumeroIdentificacion() + "</li>");
            out.println("<ul>");
            for (Vehiculo vehiculo : conductor.getVehiculos()) {
                out.println("<li>Placa: " + vehiculo.getPlaca() + " - Marca: " + vehiculo.getMarca() + "</li>");
            }
            out.println("</ul>");
        }
        
        out.println("</ul>");
        out.println("</body></html>");
    }
}