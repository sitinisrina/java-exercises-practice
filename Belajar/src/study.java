
public class study {
	
	public static int fact (int n) {
		int hasil = 1;
		for (int i = 1; i <= n; i++) {
			hasil *= i;
		}
		return hasil;
	}

	public static void main(String[] args) {
		//System.out.println(fact(6));
		// Soal Nomor 1
		int x=10;
		int y=5;
		int z=++x+y--;
		System.out.println("\n x = " + x);
		System.out.println("\n y = " + y);
		System.out.println("\n z = " + z);
		
		System.out.println();
		
		//Soal Nomor 2
		int a = 2;
		int b = 3 * ++a;
		System.out.println("b = "+b);
		for (int i = 1 ; i <= b+2 ; i++) {
			if (i % 6 <= 2)
				b += --a * 2 + i / 2;
			else
				b -= 7 + ++a;
		}
		System.out.println("b = "+b); 
	}

}
