import java.math.BigInteger;

public class ReviewBilanganFaktorial {

	public static void main(String[] args) {
		int angka = 100;
		long result = fakLoop(angka);
		long result2 =  fakRekursif(angka);
		BigInteger result3 = fakBG(angka);
		System.out.println("bilangan faktorial(loop) dari " + angka + " adalah " + result);
		System.out.println("bilangan faktorial(rekursif) dari " + angka + " adalah " + result2);		
		System.out.println("bilangan faktorial(BigInteger) dari " + angka + " adalah " + result3);		
	}
	
	public static long fakLoop(int maxNumb) {
		long hasil = 1;
		for(int i = 1; i<= maxNumb; i++){ 
			hasil *= i;
		}
		return hasil;
	}
	
	public static long fakRekursif(int maxNumb) {
		long hasil = 1;
		if(maxNumb == 1) {
			return 1;
		}
		long temporary = fakRekursif(maxNumb - 1);
		hasil = maxNumb * temporary;
		return hasil;
	}
	
	public static BigInteger fakBG(int maxNumb) {
		BigInteger factorial = BigInteger.ONE;
		for(int i = maxNumb; i > 0; i--) {
			factorial = factorial.multiply(BigInteger.valueOf(i));
		}
		return factorial;
	}
}
