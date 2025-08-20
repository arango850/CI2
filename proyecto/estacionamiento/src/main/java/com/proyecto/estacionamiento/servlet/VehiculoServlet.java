package com.proyecto.estacionamiento.servlet;

import com.proyecto.estacionamiento.model.Vehiculo;
import com.proyecto.estacionamiento.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@Controller
@WebServlet("/vehiculos")
public class VehiculoServlet extends HttpServlet {

    @Autowired
    private VehiculoService vehiculoService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Vehiculo> vehiculos = vehiculoService.obtenerTodos();
        req.setAttribute("vehiculos", vehiculos);
        req.getRequestDispatcher("/WEB-INF/views/vehiculos.jsp").forward(req, resp);
    }
}

