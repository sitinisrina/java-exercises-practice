package EAS;

public class KuisNo1 {

	public static void main(String[] args) {
		double[] x = {7.1, 3.0, 5.5, 2.5, 5.5, 9.2,1.1};
		System.out.println("Array x: ");
		printArray(x);
		double e = 5.5;
		System.out.println("\n\nBanyaknya " + e + " di x adalah " + countElement(x, e));
	}
	
	public static void printArray(double[] a) {
		for(int i = 0; i < a.length; i++) {
			System.out.print(a[i] + ", ");
		}
	}
	
	public static int countElement(double[]a, double e) {
		int n = 0;
		for(int i = 0; i < a.length; i++) {
			if(e == a[i]) {
				n++;
			}
		}
		return n;
	}
}

/* 
   */