
import java.util.Scanner;

public class soalKuis1 {

	public static void main(String[] args) {
//		Scanner project = new Scanner(System.in);
//		System.out.print("Masukkan angka: ");
//		double angka = project.nextDouble();
//		System.out.print("Masukkan beda: ");
//		double beda = project.nextDouble();
//		System.out.print("Masukkan deret: ");
//		double deret = project.nextDouble();
//		
//		System.out.println();
//		System.out.println("Masukkan jumlah deret: ");
//		
//		for (int i = 0; i < deret; i++) {
//			System.out.print(angka + " ");
//			angka += beda;
//			beda *= 2;
//		}
//		int n = 5;
//		double totalDeret = 0;
//		for (int i = 1; i <= n; i++) {
//			totalDeret += (double)1/i;
//			System.out.println((double)1/i);
//		}
//		System.out.println(totalDeret);
/*		int row = 10;
		int column = 0;
		while ( row >= 1 ) {
			column = 1;
			while ( column <= 10 ){
				System.out.print( row % 2 == 1 ? "<" : ">" );
				++column;
			} // end while dalam
			--row;
			System.out.println();
		}*/ // end while luar
		
		Scanner project = new Scanner(System.in);
		System.out.print("Masukkan jumlah mahasiswa: ");
		int mahasiswa = project.nextInt();
		project.close();
		int n = mahasiswa;
		double xTotal = 0.0;
		for (int i =1; i <= n; i++) {
			System.out.print("Tinggi Mahasiswa " + i + " : ");
			double x = project.nextDouble();
			xTotal += x;
		}
		System.out.println("Rata-rata tinggi badan mahasiswa Alkom kelas c adalah " + xTotal/n);
		
//		int totalDeret = 0;
//		for (int i =1; i <= n; i+=2) {
//			totalDeret += i;
//			System.out.print(i + " + ");
//		}
//		System.out.println(";total = " + totalDeret);
		
		
	}
}
