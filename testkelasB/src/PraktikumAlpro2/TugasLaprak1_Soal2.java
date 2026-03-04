package PraktikumAlpro2;

import java.util.Scanner;

public class TugasLaprak1_Soal2 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter x: ");
		int x = input.nextInt();
		if(x < 10) {
			System.out.println("Message error, x < 10. ");
			return;
		}
		System.out.print("Enter limit: ");
		int limit = input.nextInt();
		if(limit < 50) {
			System.out.println("Message error, limit < 50");
			return;
		}
		input.close();
		
		for(int i = 1; i <= limit; i++) {
			if(i % x != 0) {
				System.out.print(i);
				if(i < limit) {
					System.out.print(", ");
				}
			}
		}
	}

}
