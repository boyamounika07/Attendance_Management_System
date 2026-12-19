package com.demo.dao;

import java.util.List;

import com.demo.model.Student;

public interface StudentDao {

	boolean register(Student student) throws Exception;

	Student findByEmail(String email) throws Exception;

	List<Student> getAllStudents() throws Exception;

	Student getStudentById(int id) throws Exception;

	boolean updateStudent(Student student) throws Exception;

	boolean deleteStudent(int id) throws Exception;

	boolean isEmailExists(String email, int excludeId) throws Exception;

	int getTotalStudents() throws Exception;
}
