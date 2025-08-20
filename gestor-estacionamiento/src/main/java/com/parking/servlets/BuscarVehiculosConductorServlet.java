package com.parking.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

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

@WebServlet("/buscarVehiculosConductor")
public class BuscarVehiculosConductorServlet extends HttpServlet {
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
        
        out.println("<html><body>");
        out.println("<h2>Buscar Vehículos por Cédula</h2>");
        out.println("<form action='/buscarVehiculosConductor' method='post'>");
        out.println("Cédula: <input type='text' name='cedula'><br>");
        out.println("<input type='submit' value='Buscar'>");
        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String cedula = request.getParameter("cedula");
        Long cedula1 = Long.parseLong(cedula);
        Conductor conductor = conductorService.getConductorByIdentification(cedula);
        
        out.println("<html><body>");
        if (conductor != null) {
            out.println("<h2>Vehículos de " + conductor.getNombre() + "</h2>");
            out.println("<ul>");
            for (Vehiculo vehiculo : conductor.getVehiculos()) {
                out.println("<li>Placa: " + vehiculo.getPlaca() + " - Marca: " + vehiculo.getMarca() + "</li>");
            }
            out.println("</ul>");
        } else {
            out.println("<h2>No se encontró un conductor con esa cédula</h2>");
        }
        out.println("</body></html>");
    }
}
