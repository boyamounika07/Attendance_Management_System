
package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.Student;
import com.demo.util.DBConnection;

public class StudentDaoImpl implements StudentDao {

    @Override
    public boolean register(Student student) throws Exception {

        String sql = "INSERT INTO students " +
                "(fullname, email, password, contact, role) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getFullname());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPassword());
            ps.setString(4, student.getContact());
            ps.setString(5, "STUDENT");

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Student findByEmail(String email) throws Exception {

        String sql = "SELECT * FROM students WHERE email=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapStudent(rs);
                }
            }
        }

        return null;
    }

    private Student mapStudent(ResultSet rs) throws SQLException {

        Student s = new Student();

        s.setId(rs.getInt("id"));
        s.setFullname(rs.getString("fullname"));
        s.setEmail(rs.getString("email"));
        s.setPassword(rs.getString("password"));
        s.setContact(rs.getString("contact"));
        s.setRole(rs.getString("role"));

        return s;
    }

    @Override
    public Student getStudentById(int id) throws Exception {

        String sql = "SELECT * FROM students WHERE id=? AND role='STUDENT'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapStudent(rs);
                }
            }
        }

        return null;
    }

    @Override
    public boolean updateStudent(Student s) throws Exception {

        String sql = "UPDATE students SET fullname=?, email=?, contact=? " +
                     "WHERE id=? AND role='STUDENT'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getFullname());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getContact());
            ps.setInt(4, s.getId());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteStudent(int id) throws Exception {

        String sql = "DELETE FROM students WHERE id=? AND role='STUDENT'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean isEmailExists(String email, int excludeId)
            throws Exception {

        String sql = "SELECT id FROM students WHERE email=? AND id<>?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, excludeId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public int getTotalStudents() throws Exception {

        String sql = "SELECT COUNT(*) FROM students WHERE role='STUDENT'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }

    @Override
    public List<Student> getAllStudents() throws Exception {

        List<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM students " +
                     "WHERE role='STUDENT' ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapStudent(rs));
            }
        }

        return list;
    }
}
