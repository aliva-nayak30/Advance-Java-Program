package controller;
import entity.Student;
import dao.Student_service;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/first")
public class StudentController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse resp) throws ServletException, IOException {
        String id = rq.getParameter("id");
        String name = rq.getParameter("name");
        String email = rq.getParameter("email");
        String regno = rq.getParameter("regno");

        System.out.println("ID = " + id);
        System.out.println("NAME = " + name);
        System.out.println("EMAIL = " + email);
        System.out.println("REGNO = " + regno);

        if (id == null || id.isEmpty()) {
            resp.getWriter().println("Student ID is null");
            return;
        }
        Student s1 = new Student();
        s1.setId(Integer.parseInt(id));
        s1.setName(name);
        s1.setEmail(email);
        s1.setRegno(Integer.parseInt(regno));

        try {
            int rows = Student_service.register(s1);
            if (rows > 0) {
                resp.sendRedirect("Login.html");
            } else {
                resp.getWriter().println("Registration failed");
            }
        } catch (Exception e) {

            resp.getWriter().println(
                    "Register failed: " + e.getMessage()
            );
        }
    }
}