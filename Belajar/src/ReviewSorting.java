import java.util.Scanner;

public class ReviewSorting {

	public static void main(String[] args) {
		System.out.println("The Numbers: ");
		int[] nums = new int[5];
		for(int i = 0; i < nums.length; i++) {
			nums[i] = (int)(Math.random() * 10);
			System.out.print(nums[i]);
			if(i < nums.length-1) {
				System.out.print(", ");
			}
		}
		Scanner input = new Scanner(System.in);
		System.out.println("\nApakah anda mau mengurutkan dari kecil ke besar atau sebaliknya? [T/F] ");
		Boolean ascending = input.nextBoolean();
		System.out.println(ascending);
		//pseudo code
		//if input is Y then "is ascending"
		//else then "is descending"
		if(ascending){
			System.out.println("After Ascending: ");
		}
		else {
			System.out.println("After Descending: ");
		}
		bubbleSort(nums, ascending);
		for(int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if(i < nums.length-1) {
				System.out.print(", ");
			}
		}
	}

	public static void bubbleSort(int[] arr, boolean asc) {
		int n = arr.length;
		int temp = 0;
		if(asc) {
			for (int i = 0; i < n; i++) {
				for(int j = 1; j < (n - i); j++) {
					if (arr[j-1] > arr[j]) {
						temp = arr[j-1];
						arr [j-1] = arr[j];
						arr[j] = temp;
					}
				}
			}	
		}
		else {
			for (int k = 0; k < n; k++) {
				for(int l = 1; l < (n - k); l++) {
					if (arr[l-1] < arr[l]) {
						temp = arr[l];
						arr[l] = arr[l-1];
						arr[l-1] = temp;
					}
				}
			}
		}
	}
}
