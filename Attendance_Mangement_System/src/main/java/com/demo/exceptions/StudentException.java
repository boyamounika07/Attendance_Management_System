package com.demo.exceptions;

public class StudentException extends Exception{

	public StudentException(String msg) {
                   super(msg);
	}
	
	public StudentException(String msg,Throwable cause) {
		  super(msg,cause);
	}
}
