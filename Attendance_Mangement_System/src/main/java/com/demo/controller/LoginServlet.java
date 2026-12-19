
package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.exceptions.InvalidCredentialsException;
import com.demo.exceptions.StudentException;
import com.demo.model.Student;
import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private StudentService service;

    @Override
    public void init() throws ServletException {
        service = new StudentServiceImpl();
    }

    // GET - Display login page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/login.jsp")
               .forward(request, response);
    }

    // POST - Process login
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validate input
        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            request.setAttribute("error",
                    "Please enter email and password.");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
            return;
        }

        try {

            // Authenticate student
            Student student = service.login(
                    email.trim(),
                    password
            );

            if (student == null) {
                request.setAttribute("error",
                        "Invalid email or password.");

                request.getRequestDispatcher("/login.jsp")
                       .forward(request, response);
                return;
            }

            // Get user role
            String role = student.getRole();

            if (role == null || role.trim().isEmpty()) {
                request.setAttribute("error",
                        "User role is missing in database.");

                request.getRequestDispatcher("/login.jsp")
                       .forward(request, response);
                return;
            }

            role = role.trim().toUpperCase();

            // Create new session
            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);

            session.setAttribute("studentId", student.getId());
            session.setAttribute("fullname", student.getFullname());
            session.setAttribute("email", student.getEmail());
            session.setAttribute("role", role);

            session.setMaxInactiveInterval(20 * 60);

            // Admin login
            if ("ADMIN".equals(role)) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/students/dashboard"
                );

            }

            // Student login
            else if ("STUDENT".equals(role)) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/students/profile"
                );

            }

            // Invalid role
            else {

                session.invalidate();

                request.setAttribute("error",
                        "Invalid user role. Contact administrator.");

                request.getRequestDispatcher("/login.jsp")
                       .forward(request, response);
            }

        }
        catch (InvalidCredentialsException e) {

            request.setAttribute("error",
                    "Invalid email or password.");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);

        }
        catch (StudentException e) {

            getServletContext().log("Login error", e);

            request.setAttribute("error",
                    "Unable to login. Please try again.");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }
}
