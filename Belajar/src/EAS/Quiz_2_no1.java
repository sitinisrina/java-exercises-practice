package EAS;
import java.util.Scanner;
public class Quiz_2_no1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Bilangan bulat pertama: ");
		int first = sc.nextInt();
		System.out.print("Bilangan bulat kedua: ");
		int second = sc.nextInt();
		sc.close();
		if (first != second) {
			System.out.println(first + " != " + second);
		}
		 if (first < second) {
			System.out.println(first + " < " + second);
		}
		 if (first <= second) {
			System.out.println(first + " <= " + second);
		}
	}

}
