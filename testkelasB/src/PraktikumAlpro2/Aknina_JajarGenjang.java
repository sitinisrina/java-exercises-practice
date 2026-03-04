package PraktikumAlpro2;

import java.util.Scanner;

public class Aknina_JajarGenjang {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Input alas: ");
		int alas = input.nextInt();
		System.out.print("Input tinggi: ");
		int tinggi = input.nextInt();
		input.close();
		
		for(int i = 1; i <= tinggi; i++) {
			for(int k = 0; k < alas; k++) {
				System.out.print("*");
			}
			System.out.println();
			for(int j = 0; j < i ; j++) {
				System.out.print(" ");
			}
		}
		
	}

}
