import java.util.Scanner;
public class KuisNo3VersiAlip {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
	    System.out.print("Masukkan jumlah baris segitiga Pascal: ");
	    int n = input.nextInt();
	    input.close();
	    int[][] pascalTriangle = new int[n][n];
	        
	    for (int i = 0; i < n; i++) {
	    	pascalTriangle[i][0] = 1;
	        for (int j = 1; j <= i; j++) {
	        	pascalTriangle[i][j] = pascalTriangle[i - 1][j - 1] + pascalTriangle[i - 1][j];
	        }
	    }
	        
	    // Menampilkan segitiga Pascal
	    System.out.println("Segitiga Pascal:");
	    for (int i = n-1; i >= 0; i--) {
	        for (int j = 0; j <= i; j++) {
	        	System.out.print(pascalTriangle[i][j] + " ");
	        }
	        System.out.println();
	    }
	}
}
