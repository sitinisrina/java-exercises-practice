package EAS;
import java.util.Scanner;
public class Latihan1 {
	public static void nilaiNilai(int marks) {
		if (marks >= 0 && marks <= 40) {
			System.out.println("E");
		}
		else if (marks > 40 && marks <= 55) {
			System.out.println("D");
		}
		else if (marks > 55 && marks <= 60) {
			System.out.println("C");
		}
		else if (marks > 60 && marks <= 65) {
			System.out.println("BC");
		}
		else if (marks > 65 && marks <= 75) {
			System.out.println("B");
		}
		else if (marks > 75 && marks <= 85) {
			System.out.println("AB");
		}
		else if (marks > 85 && marks <= 100) {
			System.out.println("A");
		}
	}

	public static void main(String[] args) {
		Scanner nilai = new Scanner(System.in);
		System.out.print("Masukkan nilai: ");
		int n = nilai.nextInt();
		nilaiNilai(n);
		nilai.close();
	}

}
