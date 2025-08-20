package com.exaple.parking.servlet;

import com.exaple.parking.model.Vehicle;
import com.exaple.parking.service.VehicleService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/searchVehicle")
public class SearchVehicleServlet extends HttpServlet {

    @Autowired
    private VehicleService vehicleService;

    @Override
    public void init() throws ServletException {
        super.init();
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String licensePlate = request.getParameter("licensePlate");
        Optional<Vehicle> vehicle = vehicleService.getVehicleByLicensePlate(licensePlate);

        if (vehicle.isPresent()) {
            request.setAttribute("vehicle", vehicle.get());
            request.getRequestDispatcher("/WEB-INF/views/vehicle-details.jsp").forward(request, response);
        } else {
            response.getWriter().write("Vehicle not found.");
        }
    }
}
