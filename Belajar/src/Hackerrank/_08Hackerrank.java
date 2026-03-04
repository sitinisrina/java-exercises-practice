package Hackerrank;
import java.util.Scanner;

public class _08Hackerrank {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("");
		String A = sc.next();
		System.out.print("");
		String B = sc.next();
		sc.close();
		
		String s1 = A.substring(0,1).toUpperCase();
		String s2 = A.substring(1);
		String fin1 = s1 + s2;
		String s3 = B.substring(0,1).toUpperCase();
		String s4 = B.substring(1);
		String fin2 = s3 + s4;

		System.out.println(A.length() + B.length());
		System.out.println(A.compareTo(B) > 0 ? "Yes" : "No");
		System.out.println(fin1 + " " + fin2);
		
	}

}
