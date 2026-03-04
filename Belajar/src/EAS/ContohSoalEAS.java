package EAS;

public class ContohSoalEAS {

	private static int primes[] = { 2, 3, 5, 7, 11, 13, 17, 19 };
	
	public static void faktor(int n) {
		int i = 0;
		while (i < 8) {
			int d = primes[i];
			if ((n % d) == 0) {
				System.out.printf("%d ", d);
				faktor(n/d);
				return;
			}
			i = i + 1;
		}
		System.out.print("\n");
		return;
	}
	
	public static void main(String[] args) {
		faktor(12);
	}

}
