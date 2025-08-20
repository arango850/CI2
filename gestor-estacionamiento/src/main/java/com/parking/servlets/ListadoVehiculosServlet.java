package com.parking.servlets;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import com.parking.model.Vehiculo;
import com.parking.service.VehiculoService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/listar-vehiculos")
public class ListadoVehiculosServlet extends HttpServlet {
    
    @Autowired
    private VehiculoService vehiculoService;

    @Override
    public void init() throws ServletException {
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Vehiculo> vehiculos = vehiculoService.getAllVehiculos();
        request.setAttribute("vehiculos", vehiculos);
        request.getRequestDispatcher("/WEB-INF/views/listadoVehiculos.jsp").forward(request, response);
    }
}
