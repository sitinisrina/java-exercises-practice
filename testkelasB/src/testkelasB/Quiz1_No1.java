package testkelasB;

public class Quiz1_No1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 1;
		int[] set = new int[1];
		set[0]=10;
		System.out.println("1. Angka :"+ number +" dan himpunan[0] :"+ set[0]);
		myMethod(number,set);
		System.out.println("2. Angka :" + number +" dan himpunan[0] :" + set[0]);
	}
	
	public static void myMethod(int a, int[] b) {
		a = 5;
		b[0] = a;
	}

}
