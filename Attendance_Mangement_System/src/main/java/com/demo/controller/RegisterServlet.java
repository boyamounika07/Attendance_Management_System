
package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.exceptions.DuplicateEmailException;
import com.demo.exceptions.StudentException;
import com.demo.model.Student;
import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private StudentService service;

    @Override
    public void init() throws ServletException {
        service = new StudentServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher("/register.jsp")
           .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String name = req.getParameter("fullname");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String contact = req.getParameter("contact");

        if (name == null || email == null ||
            password == null || contact == null ||
            name.trim().isEmpty() ||
            email.trim().isEmpty() ||
            password.isEmpty() ||
            contact.trim().isEmpty()) {

            req.setAttribute("error", "All fields are required.");

            req.getRequestDispatcher("/register.jsp")
               .forward(req, resp);
            return;
        }

        try {
            Student student = new Student();

            student.setFullname(name.trim());
            student.setEmail(email.trim());
            student.setPassword(password);
            student.setContact(contact.trim());
            student.setRole("STUDENT");

            service.register(student);

            resp.sendRedirect(
                req.getContextPath() + "/login?registered=success"
            );

        } catch (DuplicateEmailException e) {

            req.setAttribute("error",
                "This email is already registered.");

            req.getRequestDispatcher("/register.jsp")
               .forward(req, resp);

        } catch (StudentException e) {

            log("Registration failed", e);

            req.setAttribute("error",
                "Registration failed. Please try again.");

            req.getRequestDispatcher("/register.jsp")
               .forward(req, resp);
        }
    }
}
