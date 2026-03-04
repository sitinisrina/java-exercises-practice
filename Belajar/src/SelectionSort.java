public class SelectionSort {
	public static void showArray(int[] arr) {
		for (int i : arr) {
			System.out.print(i + ", ");
//			if (i < arr.length - 1) {
//				System.out.print(", ");
//			}
		}
	}
	
	public static void ascendingSelectionSort(int[] angka) {
		int count = angka.length;
		for (int i = 0; i < count-1; i++) {
			//Mencari angka terkecil
			int temporary = i;
			for (int j = (i + 1); j < count; j++ ) 
				if (angka[j] < angka[temporary]) 
					temporary = j;
			//Setelah ketemu angka terkecil, diswap
			int nomer = angka[temporary];
			angka[temporary] = angka[i];
			angka[i] = nomer;
		}
	}

	public static void descendingSelectionSort(int[] angka) {
		int a = angka.length;
		for (int i = 0; i < a-1; i++) {
			// Mencari elemen terkecil
			int temporary = i;
			for (int j = (i + 1); j < a; j++ ) 
				if (angka[j] > angka[temporary]) 
					temporary = j;
			int nomer = angka[temporary];
			angka[temporary] = angka[i];
			angka[i] = nomer;
		}
	}
	
	public static int findMin(int[] nums) {
		int minNum = nums[0];
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] < minNum ) {
				minNum = nums[i];
			}
		}
		return minNum;
	}
	
	public static int findMax(int[] nums) {
		int maxNum = nums[0];
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > maxNum) {
				maxNum = nums[i];
			}
		}
		return maxNum;
	}
	
	public static void main(String[] args) {
		int[] nums = new int[10];
		for (int i = 0; i < nums.length; i++) {
			nums[i] = (int) (Math.random()*100);
		}
		System.out.println("Before Selection Sort");
		showArray(nums);
		int hasil = findMin(nums);
		System.out.println("\nBilangan terkecil adalah " + hasil);
		int hazil = findMax(nums);
		System.out.println("Bilangan terbesar adalah " + hazil);
		System.out.println("\nAfter Selection Sort(Ascending)");
		ascendingSelectionSort(nums);
		for (int j = 0; j < nums.length; j++) {
			System.out.print(nums[j]);
			if (j < nums.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println("\nAfter Selection Sort(Descending)");
		descendingSelectionSort(nums);
		for (int j = 0; j < nums.length; j++) {
			System.out.print(nums[j]);
			if (j < nums.length - 1) {
				System.out.print(", ");
			}
		}
		
	}

}
