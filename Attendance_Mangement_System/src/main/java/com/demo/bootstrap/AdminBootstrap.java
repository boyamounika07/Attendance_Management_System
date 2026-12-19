package com.demo.bootstrap;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.demo.util.DBConnection;

public class AdminBootstrap {

	 public static void main(String[] args) throws Exception {

	        String name = "Portal Admin";
	        String email = "admin@portal.com";
	        String password = "Admin@123";

	        

	        String sql = "INSERT INTO students "
	                   + "(fullname,email,password,contact,role) "
	                   + "VALUES(?,?,?,?,?)";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, name);
	            ps.setString(2, email);
	            ps.setString(3, password);
	            ps.setString(4, "9999999999");
	            ps.setString(5, "ADMIN");

	            ps.executeUpdate();

	            System.out.println("Admin account created!");
	            System.out.println("Email: " + email);
	            System.out.println("Password: " + password);
	        }
	    }
}
