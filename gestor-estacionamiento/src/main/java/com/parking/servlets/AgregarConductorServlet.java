package com.parking.servlets;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import com.parking.model.Conductor;
import com.parking.service.ConductorService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/agregar-conductor")
public class AgregarConductorServlet extends HttpServlet {

    @Autowired
    private ConductorService conductorService;

    @Override
    public void init() throws ServletException {
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String nombre = request.getParameter("nombre");
            String cargo = request.getParameter("cargo");
            String tipoIdentificacion = request.getParameter("tipoIdentificacion");
            String numeroIdentificacion = request.getParameter("numeroIdentificacion");

            boolean agregado = false;
            if (nombre != null && cargo != null && tipoIdentificacion != null && numeroIdentificacion != null &&
                !nombre.trim().isEmpty() && !cargo.trim().isEmpty() &&
                !tipoIdentificacion.trim().isEmpty() && !numeroIdentificacion.trim().isEmpty()) {

                Conductor conductor = new Conductor(nombre, cargo, tipoIdentificacion, numeroIdentificacion);
                conductorService.addConductor(conductor);
                agregado = true;
            }

            request.setAttribute("agregado", agregado);
            request.setAttribute("nombre", nombre);
            request.setAttribute("cargo", cargo);
            request.setAttribute("tipoIdentificacion", tipoIdentificacion);
            request.setAttribute("numeroIdentificacion", numeroIdentificacion);

            request.getRequestDispatcher("/WEB-INF/views/agregarConductor.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error interno del servidor");
        }
    }
}
