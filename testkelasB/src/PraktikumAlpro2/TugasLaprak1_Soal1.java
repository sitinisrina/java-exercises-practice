package PraktikumAlpro2;

import java.util.Scanner;

public class TugasLaprak1_Soal1 {

	public static void main(String[] args) {
		Scanner inp = new Scanner(System.in);
		System.out.print("Masukkan angka positif: ");
		int input = inp.nextInt();

		int[] hasil = fibonacci(input);
		for (int i = 0; i < hasil.length; i++) {
			System.out.print(hasil[i] + " ");
		}
		inp.close();
	}

	public static int[] fibonacci(int count) {
		int a = 1;
		int b = 1;
		int[] result = new int[count];
		result[0] = a;
		for (int i = 1; i < count; i++) {
			result[i] = a;
			a = a + b;
			b = a - b;
		}
		return result;		
	}
}
