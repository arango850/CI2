package com.proyecto.estacionamiento.servlet;

import com.proyecto.estacionamiento.model.Conductor;
import com.proyecto.estacionamiento.service.ConductorService;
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
@WebServlet("/conductores")
public class ConductorServlet extends HttpServlet {

    @Autowired
    private ConductorService conductorService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Conductor> conductores = conductorService.obtenerTodos();
        req.setAttribute("conductores", conductores);
        req.getRequestDispatcher("/WEB-INF/views/conductores.jsp").forward(req, resp);
    }
}

