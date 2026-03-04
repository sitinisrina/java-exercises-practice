package testkelasB;
import java.util.Scanner;
public class Tugas2_Searching {
	
	public static void main(String[] args) {
		System.out.println("The Data: ");
		//Masukkan angka random untuk data
		final int BANYAKNYA_DATA = 10000;
		int[] nums = new int[BANYAKNYA_DATA];
		for(int i = 0; i < nums.length; i++) {
			nums[i] = (int)(Math.random() * 1000000);
		}	
		//Sorting deretan angka tersebut hingga bisa di search
		sorting(nums);
		for(int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if(i < nums.length-1) {
				System.out.print(", ");
			}
		}
		//Input data yang ingin dicari
		Scanner input = new Scanner(System.in);
		System.out.print("\nEnter data you want to search: ");
		int key = input.nextInt();
		input.close();
		
		//Memulai pencarian dengan method seqSearch
		int index1 = seqSearch(nums, key);
		if(index1 != 0) {
			System.out.println("Number " + key + " is in order " + index1 + " - Sequential Search");
		}
		else {
			System.out.println("Number " + key + " is not found - Sequential Search");
		}
		
		//Memulai pencarian dengan method seqSearch
		int index2 = binSearch(nums, key);
		if(index2 != 0) {
			System.out.println("Number " + key + " is in order " + index2 + " - Binary Search");
		}
		else {
			System.out.println("Number " + key + " is not found - Binary Search");
		}
		
		

	}
	
	public static int seqSearch(int[] nums, int key) {
		int k = 0;
		int n = nums.length;
		boolean ketemu = false;
		while(k < n && ketemu == false) {
			if(key == nums[k]) {
				ketemu = true;
			}
			else {
				k += 1;
			}
		}
		if(ketemu)
			return k + 1;
		else
			return 0;
	}

	public static int binSearch(int[] data, int key) {
		int bawah = 0;
		int atas = data.length - 1; 
		int counter = 0;
		while(atas >= bawah) {
			counter++;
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
		return 0;
	}

	
	public static void sorting (int[] a) {
		int n = a.length;
		int temporary = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 1; j < n; j++) {
				if (a[j-1] > a[j]) {
					temporary = a[j-1];
					a[j-1] = a[j];
					a[j] = temporary;
				}
			}
		}
	}

}
