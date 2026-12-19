
package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.Attendance;
import com.demo.util.DBConnection;

public class AttendanceDaoImpl implements AttendanceDao {

    // Convert ResultSet into Attendance object
    private Attendance map(ResultSet r) throws SQLException {

        Attendance a = new Attendance();

        a.setId(r.getInt("id"));
        a.setStudentName(r.getString("student_name"));
        a.setRollNumber(r.getString("roll_number"));
        a.setAttendanceDate(r.getDate("attendance_date"));
        a.setStatus(r.getString("status"));
        a.setRemarks(r.getString("remarks"));

        return a;
    }

    // Display all attendance records
    public List<Attendance> findAll() throws Exception {

        List<Attendance> list = new ArrayList<>();

        String q = "SELECT * FROM attendance_records ORDER BY attendance_date DESC, id DESC";

        try (
            Connection c = DBConnection.getConnection();
            PreparedStatement p = c.prepareStatement(q);
            ResultSet r = p.executeQuery()
        ) {

            while (r.next()) {
                list.add(map(r));
            }
        }

        return list;
    }

    // Find attendance by ID
    public Attendance findById(int id) throws Exception {

        try (
            Connection c = DBConnection.getConnection();
            PreparedStatement p = c.prepareStatement(
                "SELECT * FROM attendance_records WHERE id=?"
            )
        ) {

            p.setInt(1, id);

            try (ResultSet r = p.executeQuery()) {

                if (r.next()) {
                    return map(r);
                } else {
                    return null;
                }
            }
        }
    }

    // Insert attendance record
    public boolean insert(Attendance a) throws Exception {

        String q = "INSERT INTO attendance_records(student_name, roll_number, attendance_date, status, remarks) VALUES(?,?,?,?,?)";

        try (
            Connection c = DBConnection.getConnection();
            PreparedStatement p = c.prepareStatement(q)
        ) {

            bind(p, a);

            return p.executeUpdate() > 0;
        }
    }

    // Update attendance record
    public boolean update(Attendance a) throws Exception {

        String q = "UPDATE attendance_records SET student_name=?, roll_number=?, attendance_date=?, status=?, remarks=? WHERE id=?";

        try (
            Connection c = DBConnection.getConnection();
            PreparedStatement p = c.prepareStatement(q)
        ) {

            bind(p, a);

            p.setInt(6, a.getId());

            return p.executeUpdate() > 0;
        }
    }

    // Set values in PreparedStatement
    private void bind(PreparedStatement p, Attendance a)
            throws SQLException {

        p.setString(1, a.getStudentName());
        p.setString(2, a.getRollNumber());
        p.setDate(3, a.getAttendanceDate());
        p.setString(4, a.getStatus());
        p.setString(5, a.getRemarks());
    }

    // Delete attendance record
    public boolean delete(int id) throws Exception {

        try (
            Connection c = DBConnection.getConnection();
            PreparedStatement p = c.prepareStatement(
                "DELETE FROM attendance_records WHERE id=?"
            )
        ) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }

    // Count all attendance records
    public int countAll() throws Exception {

        return count(
            "SELECT COUNT(*) FROM attendance_records",
            null
        );
    }

    // Count today's attendance based on status
    public int countToday(String status) throws Exception {

        return count(
            "SELECT COUNT(*) FROM attendance_records WHERE attendance_date=CURDATE() AND status=?",
            status
        );
    }

    // Common count method
    private int count(String q, String v) throws Exception {

        try (
            Connection c = DBConnection.getConnection();
            PreparedStatement p = c.prepareStatement(q)
        ) {

            if (v != null) {
                p.setString(1, v);
            }

            try (ResultSet r = p.executeQuery()) {

                if (r.next()) {
                    return r.getInt(1);
                }

                return 0;
            }
        }
    }
}
