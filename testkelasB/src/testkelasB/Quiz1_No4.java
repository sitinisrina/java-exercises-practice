package testkelasB;

public class Quiz1_No4 {
	
	public static void main(String[] args) {
		int[] a = {1,2,3,4,4};
		int x = 4;
		linearSearch(a, x);
 	}
	
	public static void linearSearch(int[]a , int x) {
		int i = 1;
		while(i <= a.length && a[i] != x) {
			i += 1;
		}
		
		
	}
}
