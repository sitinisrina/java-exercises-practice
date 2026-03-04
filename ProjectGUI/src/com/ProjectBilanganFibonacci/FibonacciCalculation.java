package com.ProjectBilanganFibonacci;

public class FibonacciCalculation {
//		public static void main(String[] args) {
//		final int MAX_BARIS_FIB  = 40;
//		int[] fib = fibonacciFunction(MAX_BARIS_FIB);
//		for (int i = 0; i < fib.length; i++) {
//			System.out.print(fib[i] + " ");
//	    }
//		System.out.println();
//		try {
//			int key = 1974;
//			checkInput(key);
//			int indeks = searchingBinary(fib, key) ;
//			
//			if(indeks != -1) {
//				System.out.println("Angka " + key + " berada pada urutan ke " + indeks);
//			}
//			else {
//				System.out.println("Angka " + key + " tidak ditemukan");
//			}
//		}
//		catch(LengthException e) {
//			System.out.println(e.getMessage());
//		}
//		catch(NumbersCantBeTheSameException e) {
//			System.out.println(e.getMessage());
//		}
//		finally {
//			System.out.println("FINAL");
//		}
//	
//	}
	
	public static int[] fibonacciFunction(int count){
		int a = 2;
		int b = 3;
		int[] result = new int[count];
		for (int i = 0; i < count; i++) {
			result[i] = a;
			int next = a + b;
			a = b;
			b = next;
		}
		return result;
	}
	
	public static int searchingBinary(int[] data, int key) {
		int bawah = 0;
		int atas = data.length - 1;
		while(atas >= bawah) {
			int tengah = (bawah + atas) / 2;
			if(key == data[tengah]) {
				return tengah + 1;
			}
			else if(key < data[tengah]){
				atas = tengah -1;
			}
			else {
				bawah = tengah + 1;
			}
		}
		return -1;
	}

	public static boolean checkInput(int n) throws LengthException, NumbersCantBeTheSameException {
		String number = String.valueOf(n);
		if (number.length() != 4) {
			throw new LengthException();
		}
		char a = number.charAt(0);
		char b = number.charAt(1);
		char c = number.charAt(2);
		char d = number.charAt(3);
		if (a == b || a == c || a == d || b == c || b == d || c ==d) {
			throw new NumbersCantBeTheSameException();
		}
			return false;
	}
	
}
