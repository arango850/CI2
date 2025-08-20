package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ServletE1", urlPatterns = {"/servlet-e1"})
public class ServletE1 extends HttpServlet {

    public void init() {
        System.out.println("ServletE1 is being initialized");
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        response.setContentType("TEXT/HTML");
        PrintWriter out = response.getWriter();
        out.println("<html>");
        out.println("<head><title>ServletE1</title></head>");
        out.println("<body>");
        out.println("<h1>Hello from ServletE1</h1>");
        out.println("</body>");
        out.println("</html>");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("TEXT/HTML");
        PrintWriter out = response.getWriter();
        out.println("<html>");
        out.println("<head><title>ServletE1 POST</title></head>");
        out.println("<body>");
        out.println("<h1>POST request received by ServletE1</h1>");
        out.println("</body>");
        out.println("</html>");
    }

    public void destroy() {
        System.out.println("ServletE1 is being destroyed");
    }

}
