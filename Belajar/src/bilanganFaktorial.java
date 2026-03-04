
public class bilanganFaktorial {
		
	public static void main(String[] args) {
		int angka = 5;
		long number = 1;
		
		for (int i = 1; i <= angka; i++) {
			number = number * i;
		}
		System.out.println("factorial of " + angka + " is " + number);
	}
}
