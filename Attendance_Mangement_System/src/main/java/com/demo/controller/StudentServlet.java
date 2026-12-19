package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.exceptions.DuplicateEmailException;
import com.demo.exceptions.StudentException;
import com.demo.exceptions.StudentNotFoundException;
import com.demo.model.Student;
import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;
@WebServlet("/students/*")
public class StudentServlet extends HttpServlet{

	private StudentService service;

	@Override
	public void init() {
		service = new StudentServiceImpl();
	}

	// loged user admn or not
	private boolean isAdmin(HttpServletRequest request) {

		HttpSession session = request.getSession(false);

		return session != null && "ADMIN".equals(session.getAttribute("role"));
	}

	// Display error page
	private void showError(HttpServletRequest request, HttpServletResponse response, String message)
			throws ServletException, IOException {

		request.setAttribute("error", message);

		request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
	}

	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getPathInfo();

		try {

			// stdnt profl
			if ("/profile".equals(action)) {

				Integer id = (Integer) request.getSession(false).getAttribute("studentId");

				Student student = service.getStudentById(id);

				request.setAttribute("student", student);

				request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
			}

			// admn dsshbrd
			else if ("/dashboard".equals(action)) {

				if (!isAdmin(request)) {
					response.sendError(HttpServletResponse.SC_FORBIDDEN);
					return;
				}

				request.setAttribute("totalStudents", service.getTotalStudents());

				request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
			}

			// stdnt list
			else if ("/list".equals(action)) {

				if (!isAdmin(request)) {
					response.sendError(HttpServletResponse.SC_FORBIDDEN);
					return;
				}

				request.setAttribute("students", service.getAllStudents());

				request.getRequestDispatcher("/WEB-INF/views/student-list.jsp").forward(request, response);
			}

			// add new stuent
			else if ("/new".equals(action)) {

				if (!isAdmin(request)) {
					response.sendError(HttpServletResponse.SC_FORBIDDEN);
					return;
				}

				request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
			}

			// opn edited foem
			else if ("/edit".equals(action)) {

				if (!isAdmin(request)) {
					response.sendError(HttpServletResponse.SC_FORBIDDEN);
					return;
				}

				int id = Integer.parseInt(request.getParameter("id"));

				Student student = service.getStudentById(id);

				request.setAttribute("student", student);

				request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
			}

			else {

				response.sendError(HttpServletResponse.SC_NOT_FOUND);
			}

		} catch (StudentNotFoundException e) {

			showError(request, response, e.getMessage());

		} catch (NumberFormatException e) {

			showError(request, response, "Invalid student ID.");

		} catch (StudentException e) {

			getServletContext().log("Student GET error", e);

			showError(request, response, "Unable to process your request.");
		}
	}

	

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String action = request.getPathInfo();

		// admn athrzn
		if (!isAdmin(request)) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN);
			return;
		}

		try {

			// create stdnt
			if ("/create".equals(action)) {

				String fullname = request.getParameter("fullname");
				String email = request.getParameter("email");
				String password = request.getParameter("password");
				String contact = request.getParameter("contact");

				Student student = new Student(fullname, email, password, contact);

				service.register(student);

				response.sendRedirect(request.getContextPath() + "/students/list");
			}

			// updt tdnt
			else if ("/update".equals(action)) {

				int id = Integer.parseInt(request.getParameter("id"));

				Student student = new Student();

				student.setId(id);
				student.setFullname(request.getParameter("fullname"));
				student.setEmail(request.getParameter("email"));
				student.setContact(request.getParameter("contact"));

				service.updateStudent(student);

				response.sendRedirect(request.getContextPath() + "/students/list");
			}

			// dlt stdnt
			else if ("/delete".equals(action)) {

				int id = Integer.parseInt(request.getParameter("id"));

				service.deleteStudent(id);

				response.sendRedirect(request.getContextPath() + "/students/list");
			}

			else {

				response.sendError(HttpServletResponse.SC_NOT_FOUND);
			}

		} catch (DuplicateEmailException e) {

			showError(request, response, e.getMessage());

		} catch (StudentNotFoundException e) {

			showError(request, response, e.getMessage());

		} catch (NumberFormatException e) {

			showError(request, response, "Invalid student ID.");

		} catch (StudentException e) {

			getServletContext().log("Student POST error", e);

			showError(request, response, "Operation failed. Please try again.");
		}
	}
}
