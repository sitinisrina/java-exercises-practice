
public class KuisNo3 {

	public static void main(String[] args) {
		int n = 5;
		for(int i = 0; i < n; i++) {
			for(int k = 0; k <= n-i-1; k++) {
				int rumus1 = n - i - 1;
				int c = faktorIal(rumus1)/(faktorIal(k)*faktorIal(rumus1 - k));
				System.out.print(c + " ");
			}
			System.out.println();
		}
		
	}

	public static int faktorIal(int umber) {
		int number = 1;
		if (umber == 0) {
			return 1;
		}
		for (int i = 1; i <= umber; i++) {
			number *= i;
		}
		return number;
	}
}
