package com.parking.servlets;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import com.parking.model.Conductor;
import com.parking.model.Vehiculo;
import com.parking.service.ConductorService;
import com.parking.service.VehiculoService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/agregar-vehiculo")
public class AgregarVehiculoServlet extends HttpServlet {

    @Autowired
    private VehiculoService vehiculoService;
    
    @Autowired
    private ConductorService conductorService;

    @Override
    public void init() throws ServletException {
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String placa = request.getParameter("placa");
        String cilindrajeStr = request.getParameter("cilindraje");
        String tipoCombustible = request.getParameter("tipoCombustible");
        String numeroMotor = request.getParameter("numeroMotor");
        String marca = request.getParameter("marca");
        String modeloStr = request.getParameter("modelo");
        String idConductorStr = request.getParameter("idConductor");

        boolean agregado = false;

        if (placa != null && cilindrajeStr != null && tipoCombustible != null &&
            numeroMotor != null && marca != null && modeloStr != null && idConductorStr != null) {

            try {
                int cilindraje = Integer.parseInt(cilindrajeStr);
                int modelo = Integer.parseInt(modeloStr);
                Long idConductor = Long.parseLong(idConductorStr);
                

                Conductor conductor = conductorService.getConductorByIdentification(idConductorStr);

                if (conductor != null) {
                    Vehiculo vehiculo = new Vehiculo(placa, cilindraje, tipoCombustible, numeroMotor, marca, modelo, conductor);
                    vehiculoService.addVehiculo(vehiculo);
                    agregado = true;
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        request.setAttribute("agregado", agregado);
        request.setAttribute("placa", placa);
        request.setAttribute("marca", marca);
        request.setAttribute("modelo", modeloStr);

        request.getRequestDispatcher("/WEB-INF/views/agregarVehiculo.jsp").forward(request, response);
    }
}