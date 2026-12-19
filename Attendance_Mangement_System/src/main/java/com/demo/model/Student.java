package com.demo.model;

public class Student {

	private int id;
	private String fullname;
	private String email;
	private String password;
	private String contact;
	private String role;
	
	//parameterized constructor(id,role)--remove it
	public Student(String fullname, String email, String password, String contact) {
		super();
		this.fullname = fullname;
		this.email = email;
		this.password = password;
		this.contact = contact;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	public Student() {
		// TODO Auto-generated constructor stub
	}
	//getters and setters
}
