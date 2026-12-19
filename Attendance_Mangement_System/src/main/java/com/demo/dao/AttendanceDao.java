
package com.demo.dao;

import java.util.List;
import com.demo.model.Attendance;

public interface AttendanceDao {

    List<Attendance> findAll() throws Exception;

    Attendance findById(int id) throws Exception;

    boolean insert(Attendance a) throws Exception;

    boolean update(Attendance a) throws Exception;

    boolean delete(int id) throws Exception;

    int countAll() throws Exception;

    int countToday(String status) throws Exception;
}
