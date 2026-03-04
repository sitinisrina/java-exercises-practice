
public class Luas {
	
	public static void printAtau(int maxNumber) {
		int totalAtau = 0;
		for (int i = 1; i < maxNumber; i++) {
			if ((i % 3 == 0) || (i % 5 == 0)) {
				totalAtau += i;
//				System.out.println(i);
			}
		}
		System.out.println("Total bilangan yang habis dibagi 3 atau 5 adalah " + totalAtau);
		System.out.println("----------------------");
	}
	
	public static void printDan(int maxNumbers) {
		int totalDan = 0;
		for (int i = 0; i < maxNumbers; i++) {
			if ((i % 3 == 0) && (i % 5 == 0)) {
				totalDan += i;
			}
		}
		System.out.println("Total bilangan yang habis dibagi 3 dan 5 adalah " + totalDan);
	}

	public static void main(String[] args) {
		
		System.out.println("A. Bilangan yang habis dibagi 3 atau 5 ");
		
		printAtau(1000000);
		
		System.out.println("B. Bilangan yang habis dibagi 3 dan 5 ");
		
		printDan(30);
			
	}

}
