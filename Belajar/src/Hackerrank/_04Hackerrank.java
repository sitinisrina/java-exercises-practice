package Hackerrank;

public class _04Hackerrank {

	public static void deret(int a, int b, int n) {
		int sum = a;
		for (int i = 0; i < n; i++) {
			int pangkat = (int) Math.pow(2, i) * b;
			sum = sum + pangkat;
				System.out.print(sum + " ");
		}
	}
	
	public static void main(String[] args) {
		deret(0, 2, 10);
		System.out.println();
		deret(5, 3, 5);
	}

}
