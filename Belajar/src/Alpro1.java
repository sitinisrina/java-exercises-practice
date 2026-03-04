
public class Alpro1 {
	
	public static int jumlah(int m, int n) {
		int total = 0;
		for (int i = m; i < n; i++) {
			total  += i;
		}
		return total;
	}

	public static void main(String[] args) {
		int n = jumlah(2, 5);
		System.out.println(n);
	}

}
