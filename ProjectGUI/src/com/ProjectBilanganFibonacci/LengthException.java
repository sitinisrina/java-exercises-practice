package com.ProjectBilanganFibonacci;

public class LengthException extends Exception{
	
	private static final long serialVersionUID = 1L;

	public String getMessage() {
		return "LengthException: Angka harus memiliki 4 digit ";
	}
}
