
package com.demo.service;

import java.sql.SQLException;
import java.util.List;

import com.demo.dao.StudentDao;
import com.demo.dao.StudentDaoImpl;
import com.demo.exceptions.DuplicateEmailException;
import com.demo.exceptions.InvalidCredentialsException;
import com.demo.exceptions.StudentException;
import com.demo.exceptions.StudentNotFoundException;
import com.demo.model.Student;

public class StudentServiceImpl implements StudentService {

    private StudentDao dao = new StudentDaoImpl();

    // ==============================
    // STUDENT REGISTRATION
    // ==============================

    @Override
    public void register(Student s)
            throws DuplicateEmailException, StudentException {

        try {
            validate(s, true);

            String email = s.getEmail().trim();
            s.setEmail(email);

            if (dao.findByEmail(email) != null) {
                throw new DuplicateEmailException(
                        "Email is already registered.");
            }

            s.setRole("STUDENT");

            boolean result = dao.register(s);

            if (!result) {
                throw new StudentException(
                        "Student registration failed.");
            }

        } catch (DuplicateEmailException e) {
            throw e;

        } catch (StudentException e) {
            throw e;

        } catch (Exception e) {

            if (isDuplicateKey(e)) {
                throw new DuplicateEmailException(
                        "Email is already registered.");
            }

            throw new StudentException(
                    "Registration failed.", e);
        }
    }

    // ==============================
    // STUDENT LOGIN
    // ==============================

    @Override
    public Student login(String email, String password)
            throws InvalidCredentialsException, StudentException {

        try {

            // Validate input
            if (email == null || email.trim().isEmpty()
                    || password == null || password.isEmpty()) {

                throw new InvalidCredentialsException(
                        "Please enter email and password.");
            }

            email = email.trim();

            // Find student by email
            Student student = dao.findByEmail(email);

            // Check student existence
            if (student == null) {
                throw new InvalidCredentialsException(
                        "Invalid email or password.");
            }

            // Check password
            if (student.getPassword() == null
                    || !password.equals(student.getPassword())) {

                throw new InvalidCredentialsException(
                        "Invalid email or password.");
            }

            // Check role
            if (student.getRole() == null
                    || student.getRole().trim().isEmpty()) {

                throw new StudentException(
                        "Student role is missing.");
            }

            return student;

        } catch (InvalidCredentialsException e) {
            throw e;

        } catch (StudentException e) {
            throw e;

        } catch (Exception e) {

            throw new StudentException(
                    "Login failed. Please try again.", e);
        }
    }

    // ==============================
    // GET ALL STUDENTS
    // ==============================

    @Override
    public List<Student> getAllStudents()
            throws StudentException {

        try {
            return dao.getAllStudents();

        } catch (Exception e) {
            throw new StudentException(
                    "Unable to fetch students.", e);
        }
    }

    // ==============================
    // GET STUDENT BY ID
    // ==============================

    @Override
    public Student getStudentById(int id)
            throws StudentNotFoundException, StudentException {

        try {

            Student student = dao.getStudentById(id);

            if (student == null) {
                throw new StudentNotFoundException(
                        "Student record not found.");
            }

            return student;

        } catch (StudentNotFoundException e) {
            throw e;

        } catch (Exception e) {
            throw new StudentException(
                    "Unable to fetch student.", e);
        }
    }

    // ==============================
    // UPDATE STUDENT
    // ==============================

    @Override
    public void updateStudent(Student s)
            throws StudentNotFoundException, StudentException {

        try {

            validate(s, false);

            s.setEmail(s.getEmail().trim());

            if (dao.isEmailExists(s.getEmail(), s.getId())) {
                throw new DuplicateEmailException(
                        "This email belongs to another student.");
            }

            if (!dao.updateStudent(s)) {
                throw new StudentNotFoundException(
                        "Student record not found.");
            }

        } catch (StudentNotFoundException e) {
            throw e;

        } catch (StudentException e) {
            throw e;

        } catch (Exception e) {
            throw new StudentException(
                    "Update failed.", e);
        }
    }

    // ==============================
    // DELETE STUDENT
    // ==============================

    @Override
    public void deleteStudent(int id)
            throws StudentNotFoundException, StudentException {

        try {

            if (!dao.deleteStudent(id)) {
                throw new StudentNotFoundException(
                        "Student record not found.");
            }

        } catch (StudentNotFoundException e) {
            throw e;

        } catch (Exception e) {
            throw new StudentException(
                    "Delete failed.", e);
        }
    }

    // ==============================
    // TOTAL STUDENTS
    // ==============================

    @Override
    public int getTotalStudents()
            throws StudentException {

        try {
            return dao.getTotalStudents();

        } catch (Exception e) {
            throw new StudentException(
                    "Unable to fetch dashboard statistics.", e);
        }
    }

    // ==============================
    // VALIDATION
    // ==============================

    private void validate(Student s, boolean register)
            throws StudentException {

        if (s == null) {
            throw new StudentException(
                    "Student details cannot be empty.");
        }

        if (s.getFullname() == null
                || s.getFullname().trim().length() < 3) {

            throw new StudentException(
                    "Full name must contain at least 3 characters.");
        }

        if (s.getEmail() == null
                || !s.getEmail().trim().matches(
                "^[A-Za-z0-9+._-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            throw new StudentException(
                    "Please enter a valid email address.");
        }

        if (register && (s.getPassword() == null
                || s.getPassword().length() < 8)) {

            throw new StudentException(
                    "Password must be at least 8 characters.");
        }

        if (register && s.getContact() == null) {
            throw new StudentException(
                    "Contact number is required.");
        }

        if (s.getContact() != null
                && !s.getContact().trim().isEmpty()
                && !s.getContact().matches("[6-9][0-9]{9}")) {

            throw new StudentException(
                    "Please enter a valid contact number.");
        }
    }

    // ==============================
    // DUPLICATE EMAIL CHECK
    // ==============================

    public boolean isDuplicateKey(Exception e) {

        Throwable current = e;

        while (current != null) {

            if (current instanceof SQLException) {

                SQLException sql = (SQLException) current;

                if ("23000".equals(sql.getSQLState())) {
                    return true;
                }
            }

            current = current.getCause();
        }

        return false;
    }
}
