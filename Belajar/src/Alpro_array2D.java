import java.util.*;
public class Alpro_array2D {
	public static void cetakX(int[][] x) {
		for(int i = 0; i < x.length; i++) {
			for(int j = 0; j < x[0].length; j++) {
				System.out.print(x[i][j] + " ");
			}
			System.out.println();
		}
		
	}
	
	public static void cetakY(int[][] y) {
		Scanner inp = new Scanner(System.in);
		for(int i = 0; i < y.length; i++) {
			for(int j = 0; j < y[0].length; j++) {
				System.out.print("x[" + i + j + "]= ");
				y[i][j] = inp.nextInt();
				inp.close();
			}
		}
	}

	public static void main(String[] args) {
		int[][] x = {{1,2,3},
					 {5,6,7}};
		int[][] y = new int[3][4];
		cetakX(x);
		cetakY(y);
	}

}

/* tugas: buat program untuk menyimpan,mengisi dan mencetak matriks A & B 
juga buat suatu metode/function: untuk mencari A + B yang disimpan di C; untuk mencari
AxB yang disimpan di C, jika m=n.
buat contoh pemakaian kedua function diatas.
*/