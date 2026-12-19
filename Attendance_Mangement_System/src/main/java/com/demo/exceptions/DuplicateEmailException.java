package com.demo.exceptions;

public class DuplicateEmailException extends Exception{

	public DuplicateEmailException(String msg) {
		 super(msg);
	}
}
