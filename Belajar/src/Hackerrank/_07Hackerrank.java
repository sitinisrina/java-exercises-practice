package Hackerrank;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class _07Hackerrank {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the payment: ");
		double payment = sc.nextDouble();
		sc.close();
		
		NumberFormat formatter1 = NumberFormat.getCurrencyInstance(Locale.US);
		String us = formatter1.format(payment);
		NumberFormat formatter2 = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
		String india = formatter2.format(payment);
		NumberFormat formatter3 = NumberFormat.getCurrencyInstance(Locale.CHINA);
		String china = formatter3.format(payment);
		NumberFormat formatter4 = NumberFormat.getCurrencyInstance(Locale.FRANCE);
		String france = formatter4.format(payment);
		
        System.out.println("US: " + us);
        System.out.println("India: " + india);
        System.out.println("China: " + china);
        System.out.println("France: " + france);

	}

}
