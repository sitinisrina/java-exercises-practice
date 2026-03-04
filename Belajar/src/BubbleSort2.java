
public class BubbleSort2 {
	
	public static void ascendingBubblesort (int[] a) {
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

	public static void descendingBubblesort (int[] a) {
		int n = a.length;
		int temporary = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 1; j < (n-i); j++) {
				if (a[j-1] < a[j]) {
					temporary = a[j];
					a[j] = a[j-1];
					a[j-1] = temporary;
				}
			}
		}
	}
	public static void main(String[] args) {
		System.out.println("Angka sebelum bubble sort: ");
		int nums[] = new int[10];
		for (int i =0; i < nums.length; i++) {
			nums[i] = (int) (Math.random()*100);
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print(", ");
			}
		}
		
		System.out.println("\n");
		System.out.println("Angka seseudah bubble sort:");
		System.out.println("Ascending");
		ascendingBubblesort(nums);
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print(", ");
			}
		}
		
		System.out.println("\nDescending");
		descendingBubblesort(nums);
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print
				(", ");
			}
		}
		
	}
}
