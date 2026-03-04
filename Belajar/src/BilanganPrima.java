
public class BilanganPrima {
	public static boolean isPrime(int number) {
		if (number < 2)
			return false;
		int roundedRoot = (int)(Math.ceil(Math.sqrt(number)));
		for(int i = 2; i < roundedRoot; i++) {
			if(number % i == 0) {
				return false;
			}			
		} 
		return true;
	}
	
	public static int isPrima(int number) {
		int angka = 1000;
		int roundedRoot = (int)(Math.ceil(Math.sqrt(angka)));
		for(int i = 2; i < roundedRoot; i++) {
//			if() {
//				
//			}
			System.out.println(i);
		}
		return number;
	}
	

	public static void main(String[] args) {
//		for(int i = 1; i < 1000; i++) {
//			System.out.println(i + (isPrime(i) ? " is prime" : " not prime"));
//		}
		int nums = 1000;
		System.out.println("Bilangan prima ke " + nums + " adalah ");
	}

}
