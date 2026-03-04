package Hackerrank;

import java.math.BigInteger;
import java.util.Scanner;

public class _17Hackerrank {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BigInteger a = sc.nextBigInteger();
		sc.close();
		
		System.out.println(a.isProbablePrime(50) ? "prime " : "not prime");
	}

}
