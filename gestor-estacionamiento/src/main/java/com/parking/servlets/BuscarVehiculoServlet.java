package com.parking.servlets;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import com.parking.model.Vehiculo;
import com.parking.service.VehiculoService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/buscar-vehiculo")
public class BuscarVehiculoServlet extends HttpServlet {

    @Autowired
    private VehiculoService vehiculoService;

    @Override
    public void init() throws ServletException {
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String placa = request.getParameter("placa");
        Optional<Vehiculo> vehiculo = vehiculoService.getVehiculoByPlaca(placa);

        request.setAttribute("vehiculo", vehiculo);
        request.getRequestDispatcher("/WEB-INF/views/buscarVehiculo.jsp").forward(request, response);
    }
}
