package EAS;
import java.util.Scanner;
public class LatihanEas4 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Masukkan bil integer n: ");
		int n = scan.nextInt();
		System.out.print("Hasil aneh: ");
		scan.close();
		for (int i = 0; i < n; i++) {
			System.out.print(aneh(i) + ", ");
		}
	}
	public static Integer aneh(int n) {
		if(n == 0) {
			return 1;
		}
		if(n == 1) {
			return 3;
		}
		return 3 * aneh(n-1) - 2 * aneh(n-2);
	}

}
