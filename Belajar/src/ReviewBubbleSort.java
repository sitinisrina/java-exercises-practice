
public class ReviewBubbleSort {
	//BubbleSort mengurutkan angka acak dengan cara membandingkan
	//setiap angka dengan angka setelahnya satu persatu dari atas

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
		System.out.println("Angka seseudah bubble sort: \nAscending:");
		ascendingBubblesort(nums);		
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println("\nDescending: ");
		descendingBubblesort(nums);
		for(int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if (i < nums.length) {
				System.out.print(", ");
			}
		}

	}
	
	public static void ascendingBubblesort (int[] angka) {
		int n = angka.length;
		int temporary = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 1; j < n; j++) {
				if (angka[j-1] > angka[j]) {
					temporary = angka[j-1];
					angka[j-1] = angka[j];
					angka[j] = temporary;
				}
			}
		}
	}
	
	public static void descendingBubblesort (int[] angka) {
		int n = angka.length;
		int temporary = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 1; j < n; j++) {
				if (angka[j-1] < angka[j]) {
					temporary = angka[j-1];
					angka[j-1] = angka[j];
					angka[j] = temporary;
				}
			}			
		}
	}


}

