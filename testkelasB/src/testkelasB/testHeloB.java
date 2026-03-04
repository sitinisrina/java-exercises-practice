package testkelasB;

public class testHeloB {

	public static void main(String[] args) {
		System.out.println("Luas lingkaran: " + luasLingkaran(10));
		System.out.println("Nilai terbesar: " + cariNilaiMax(3, 7));
		int[] arr = {1, 2, 5};
		System.out.println("rata-rata: " + rata_rata(arr));
	}
	
	public static double rata_rata(int[] arr) {
		int sum = 0;
		for(int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		double result = (double)sum / arr.length;
		return result;
	}
	
	public static double luasLingkaran(int r) {
		double luas = Math.PI * r * r;
		return luas;
	}
	
	public static int cariNilaiMax(int x, int y) {
		int hasil = 0;
		if(x > y) {
			hasil = x;
		}
		else {
			hasil = y;
		}
		return hasil;
	}
	//dalam sebuah method, return lebih bagus jika hanya sekali di akhir.
	
	

}
