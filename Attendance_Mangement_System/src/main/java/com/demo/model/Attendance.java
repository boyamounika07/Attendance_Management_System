package com.demo.model;
import java.sql.Date;
public class Attendance {
 private int id; private String studentName, rollNumber, status, remarks; private Date attendanceDate;
 public int getId(){return id;} public void setId(int id){this.id=id;}
 public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
 public String getRollNumber(){return rollNumber;} public void setRollNumber(String v){rollNumber=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getRemarks(){return remarks;} public void setRemarks(String v){remarks=v;}
 public Date getAttendanceDate(){return attendanceDate;} public void setAttendanceDate(Date v){attendanceDate=v;}
}
