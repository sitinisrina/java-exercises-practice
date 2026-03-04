package ExceptionHandling;

import java.util.Scanner;

public class Main {
	
	public static int bagi(int a, int b) {
		return a / b;
	}
	
	//throws untuk memberi deklarasi bahwa kita memakai class ExceptionPerkalianAneh
	//throw untuk memberi perintah baru di dalam eksekusi tersebut
	public static int kaliAneh(int a, int b) throws ExceptionPerkalianAneh {
		if(a == b) {
			throw new ExceptionPerkalianAneh();
		}
		return a * b;
	}

	public static void main(String[] args) {
//		int a = 2; // anggap ini scanner
//		int b = 1; // anggap ini scanner
		//salah satu cara untuk memeriksa runtime exception
		//yaitu memeriksa nilai yg dimasukkan dari luar
//		if(b == 0) {
//			System.out.println("tidak boleh b = 0");
//			return;
//		}
		Scanner input = new Scanner(System.in);
		try {
			System.out.print("Masukkan pembilang: ");
			int a = input.nextInt();
			System.out.print("Masukkan penyebut: ");
			int b = input.nextInt();
//			int c = bagi(a, b);
//			System.out.println("Hasil pembagian adalah: " + c);
			int d = kaliAneh(a, b);
			System.out.println("Hasil kali aneh adalah: " + d);			
//			throw new ArrayIndexOutOfBoundsException();
//			int[] nums = {1,2,3};
//			System.out.println(nums[3]);
		}
		//catch bisa banyak 
		catch (ArithmeticException e){
			System.out.println("ArithmeticException: " + e.getMessage());
			e.printStackTrace();
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
		}
//		catch(ExceptionPerkalianAneh e){
//			System.out.println("ExceptionPerkalianAneh" + e.getMessage());
//		}
		//Apabila kita membuat class exception baru maka biasanya ia akan dieksekusi di top exception class
		//jika belum di buat catch-nya sendiri
		catch(Exception e) {
			System.out.println("Handled by top exception class: " + e.getMessage());
		} 
		finally {
			//scoop finally digunakan untuk bersih" setelah melakukan try dan catch exception
			input.close();
			System.out.println("finally close scanner");
		}
		System.out.println("program keluar baik-baik");
	}

}
