
public class Piramida {
	
	public static void piramidaAngkaRataKiri(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(i + " ");
			}
			System.out.println();
		}
	}

	public static void piramidaAngkaRataKanan(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = n; j > i ; j--) {
				System.out.print(" "); 
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(i);
			}
			System.out.println();
		}
	}
	
	public static void piramidaRata(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n-i ; j++) {
				System.out.print(" "); 
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(i + " ");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		piramidaAngkaRataKiri(4);
	}
	

}
/* 
contoh rata kiri 
1 
2 2
3 3 3
4 4 4 4
 */

/*
Contoh rata kanan
     1
   2 2 
 3 3 3       
*/