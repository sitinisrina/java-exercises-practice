

public class BubbleSort {
	
	public static void bubbleSort(int[] angka) {
		int n = angka.length;
		int temp = 0;
		for (int i = 0; i < n; i++) {
			for(int j = 1; j < (n - i); j++) {
				if (angka[j-1] > angka[j]) {
					temp = angka[j-1];
					angka [j-1] = angka[j];
					angka[j] = temp;
				}
			}
		}
	}
	
	public static void bubbleSort2 (int[] angka) {
		int n = angka.length;
		int temp = 0;
		for (int i = 0; i <= n; i++) {
			for (int j = (n-1); j >= (i+1); j--) {
				if (angka[j-1] > angka[j]) {
					temp = angka[j];
					angka[j] = angka[j-1];
					angka[j-1] = temp;
				}
			}
		}
	}

	public static void bubbleSort3 (int[] angka) {
		int n = angka.length;
		int temp = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 1; j < (n-i); j++) {
				if (angka[j-1] < angka[j]) {
					temp = angka[j];
					angka[j] = angka[j-1];
					angka[j-1] = temp;
				}
			}
		}
	}
	public static void main(String[] args) {
		int[] nums =  new int[10];
		System.out.print("Numbers before bubble sort: ");
		for (int i = 0; i < nums.length; i++) {
			nums[i] = (int)(Math.random()*100);
			System.out.print(nums[i] + " ");
		}
		System.out.println();
		System.out.print("Numbers after bubble sort (ascending 1): ");
		bubbleSort(nums);
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i] + " ");
		}
		System.out.println();
		System.out.print("Numbers after bubble sort (descending): ");
		bubbleSort3(nums);
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i] + " ");
		}
		System.out.println();
		System.out.print("Numbers after bubble sort (ascending 2): ");
		bubbleSort2(nums);
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i] + " ");
		}
	}

}
