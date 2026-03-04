package Hackerrank;
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class JavaExceptionHandling_TryCatch {

	public static void main(String[] args) throws Exception{
		Scanner input_user = new Scanner(System.in);
		try {
			if(!input_user.hasNextInt()) {
				throw new InputMismatchException("InputMismatchException");
			}
			int x = input_user.nextInt();
			
			if(!input_user.hasNextInt()) {
				throw new InputMismatchException("InputMismatchException");
			}
			int y = input_user.nextInt();	
			
			if(y == 0) {
				throw new ArithmeticException("ArithmeticException: / by zero");
			}
			System.out.println(x/y);
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		catch(InputMismatchException e) {
			System.out.println(e.getMessage());
		}
		finally {
			input_user.close();
		}
		System.out.println("nana");
	}
}
