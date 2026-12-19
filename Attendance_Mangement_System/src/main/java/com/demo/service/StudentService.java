package com.demo.service;

import java.util.List;

import com.demo.exceptions.DuplicateEmailException;
import com.demo.exceptions.InvalidCredentialsException;
import com.demo.exceptions.StudentException;
import com.demo.exceptions.StudentNotFoundException;
import com.demo.model.Student;

public interface StudentService {

	void register(Student student) throws DuplicateEmailException, StudentException;

	Student login(String email, String password) throws InvalidCredentialsException, StudentException;

	List<Student> getAllStudents() throws StudentException;

	Student getStudentById(int id) throws StudentNotFoundException, StudentException;

	void updateStudent(Student student) throws StudentNotFoundException, StudentException;

	void deleteStudent(int id) throws StudentNotFoundException, StudentException;

	int getTotalStudents() throws StudentException;
}
