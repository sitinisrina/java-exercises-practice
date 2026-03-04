package com.ProjectBilanganFibonacci;

public class NumbersCantBeTheSameException extends Exception{
	
	private static final long serialVersionUID = 1L;

	public String getMessage() {
		return "NumbersCantBeTheSameException: masing-masing digit tidak boleh sama ";
	}

}
