
public class fungsiFaktorial {
	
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
	
	public static int fakRekursif(int maxNumber) {
		int number = 1;
		if (maxNumber == 1) {
			return 1;
		}
		int temporary = fakRekursif(maxNumber - 1);
		number = maxNumber * temporary;
//		number = maxNumber * fakRekursif(maxNumber - 1);
		return number;		
	}
	
	public static int fakIteratif(int maxNumber) {
		int number = 0;
		for (int i = 1; i <= maxNumber; i++ ) {
			number += i;
		}
		return number;
	}
	
	
	public static void main(String[] args) {
		int num = 3;
		int fact = faktorIal(num);
		//int fact = fakRekursif(num);
		System.out.println("factorial of "+ num + " is " + fact );
	}
	
	
}
