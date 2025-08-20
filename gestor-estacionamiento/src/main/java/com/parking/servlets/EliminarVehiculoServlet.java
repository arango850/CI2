package com.parking.servlets;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import com.parking.service.VehiculoService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/eliminar-vehiculo")
public class EliminarVehiculoServlet extends HttpServlet {

    @Autowired
    private VehiculoService vehiculoService;

    @Override
    public void init() throws ServletException {
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");

        boolean eliminado = false;
        try {
            Long id = Long.parseLong(idParam);
            vehiculoService.deleteVehiculoByPlaca(id);
            eliminado = true;
        } catch (NumberFormatException e) {
            eliminado = false;
        }

        request.setAttribute("eliminado", eliminado);
        request.setAttribute("id", idParam);

        request.getRequestDispatcher("/WEB-INF/views/eliminarVehiculo.jsp").forward(request, response);
    }
}
