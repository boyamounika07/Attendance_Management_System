
package com.demo.controller;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.dao.AttendanceDao;
import com.demo.dao.AttendanceDaoImpl;
import com.demo.model.Attendance;

@WebServlet("/attendance/*")
public class AttendanceServlet extends HttpServlet {

    private AttendanceDao dao;

    // Initialize DAO object
    public void init() {
        dao = new AttendanceDaoImpl();
    }

    // Check admin login
    private boolean admin(HttpServletRequest r) {

        HttpSession s = r.getSession(false);

        return s != null &&
               "ADMIN".equals(s.getAttribute("role"));
    }

    // Display error message
    private void error(HttpServletRequest r,
                       HttpServletResponse p,
                       String m)
            throws ServletException, IOException {

        r.setAttribute("error", m);

        r.getRequestDispatcher(
            "/WEB-INF/views/error.jsp"
        ).forward(r, p);
    }

    // Handle GET requests
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        if (!admin(req)) {
            res.sendRedirect(
                req.getContextPath() + "/login.jsp"
            );
            return;
        }

        String a = req.getPathInfo();

        try {

            // Dashboard
            if ("/dashboard".equals(a)) {

                req.setAttribute(
                    "totalRecords", dao.countAll()
                );

                req.setAttribute(
                    "presentToday", dao.countToday("PRESENT")
                );

                req.setAttribute(
                    "absentToday", dao.countToday("ABSENT")
                );

                req.getRequestDispatcher(
                    "/WEB-INF/views/dashboard.jsp"
                ).forward(req, res);
            }

            // Attendance list
            else if ("/list".equals(a)) {

                req.setAttribute(
                    "records", dao.findAll()
                );

                req.getRequestDispatcher(
                    "/WEB-INF/views/attendance-list.jsp"
                ).forward(req, res);
            }

            // New attendance form
            else if ("/new".equals(a)) {

                req.getRequestDispatcher(
                    "/WEB-INF/views/attendance-form.jsp"
                ).forward(req, res);
            }

            // Edit attendance
            else if ("/edit".equals(a)) {

                Attendance item = dao.findById(
                    Integer.parseInt(req.getParameter("id"))
                );

                if (item == null) {

                    error(
                        req,
                        res,
                        "Attendance record not found."
                    );

                    return;
                }

                req.setAttribute("attendance", item);

                req.getRequestDispatcher(
                    "/WEB-INF/views/attendance-form.jsp"
                ).forward(req, res);
            }

            // Invalid URL
            else {
                res.sendError(404);
            }

        } catch (Exception e) {

            getServletContext().log(
                "Attendance GET failed", e
            );

            error(
                req,
                res,
                "Unable to load attendance data. Check database configuration."
            );
        }
    }

    // Handle POST requests
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        if (!admin(req)) {
            res.sendError(403);
            return;
        }

        String action = req.getPathInfo();

        try {

            // Save or update attendance
            if ("/save".equals(action) ||
                "/update".equals(action)) {

                Attendance a = new Attendance();

                String id = req.getParameter("id");

                if (id != null && !id.isBlank()) {

                    a.setId(Integer.parseInt(id));
                }

                a.setStudentName(
                    req.getParameter("studentName").trim()
                );

                a.setRollNumber(
                    req.getParameter("rollNumber").trim()
                );

                a.setAttendanceDate(
                    Date.valueOf(
                        req.getParameter("attendanceDate")
                    )
                );

                a.setStatus(
                    req.getParameter("status")
                );

                a.setRemarks(
                    req.getParameter("remarks")
                );

                // Validate student details
                if (a.getStudentName().isBlank() ||
                    a.getRollNumber().isBlank()) {

                    throw new IllegalArgumentException(
                        "Student name and roll number are required."
                    );
                }

                // Insert new attendance
                if ("/save".equals(action)) {

                    dao.insert(a);
                }

                // Update existing attendance
                else {

                    dao.update(a);
                }

                res.sendRedirect(
                    req.getContextPath() + "/attendance/list"
                );
            }

            // Delete attendance
            else if ("/delete".equals(action)) {

                dao.delete(
                    Integer.parseInt(
                        req.getParameter("id")
                    )
                );

                res.sendRedirect(
                    req.getContextPath() + "/attendance/list"
                );
            }

            // Invalid action
            else {

                res.sendError(404);
            }

        } catch (Exception e) {

            getServletContext().log(
                "Attendance POST failed", e
            );

            error(
                req,
                res,
                e instanceof IllegalArgumentException
                    ? e.getMessage()
                    : "Unable to save attendance record. Check the entered values and database."
            );
        }
    }
}
