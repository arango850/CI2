package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(name = "HelloServlet", urlPatterns = {"/hello-servlet"})
public class ServletTest extends HttpServlet {

    Logger logger =  Logger.getLogger(ServletTest.class.getName());

    public void init(){
        logger.info("Servlet is being initialized");
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{

        response.setContentType("TEXT/HTML");
        PrintWriter print = response.getWriter();
        print.println("<html>");
        print.println("<head><title>Hello Servlet</title></head>");
        print.println("<body>");
        print.println("<h1>Hello, Servlet!</h1>");
        print.println("<p>This is a simple servlet response.</p>");
        print.println("</body>");
        print.println("</html>");
        
    }

    public void doPost(){
    
    }

}


