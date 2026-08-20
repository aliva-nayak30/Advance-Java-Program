package controller;

import dao.Student_service;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String regno = req.getParameter("regno");
        System.out.println("EMAIL = " + email);
        System.out.println("REGNO = " + regno);
        try {
            boolean result = Student_service.login(email, Integer.parseInt(regno));

            if (result) {
                resp.sendRedirect("Success.html");
            } else {
                resp.getWriter().println("Invalid Email or Registration Number");
            }
        } catch (Exception e) {
            resp.getWriter().println("Login failed: " + e.getMessage());
        }
    }
}