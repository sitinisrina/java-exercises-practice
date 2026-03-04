
public class ReviewSelectionSort {
//Selection Sort membaca semua angka dari atas hingga bawah dan mencari angka terkecil secara urut
//dan langsung dipindahkan pada posisinya secara urut
	
	public static void showArray(int[] arr) {
		for (int i : arr) {
			System.out.print(i + ", ");
		}
	}

	public static void main(String[] args) {
		int[] nums = new int[5];
		for (int i = 0; i < nums.length; i++) {
			nums[i] = (int) (Math.random()*100);
		}
		System.out.println("Before Selection Sort: ");
		showArray(nums);
//  		System.out.println("\n");
//		System.out.println("After Ascending:");
//		ascendingSelectionSort(nums);
//		for (int j = 0; j < nums.length; j++) {
//			System.out.print(nums[j]);
//			if (j < nums.length - 1) {
//				System.out.print(", ");
//			}
//		}
		System.out.println("\nAfter Descending:");
		descendingSelectionSort(nums);
		for (int j = 0; j < nums.length; j++) {
			System.out.print(nums[j]);
			if (j < nums.length - 1) {
				System.out.print(", ");
			}
		}

	}
	
	public static void ascendingSelectionSort(int[] angka) {
		int count = angka.length;
		for (int i = 0; i < count-1; i++) {
			int temporary = i;
			for (int j = (i + 1); j < count; j++ ) 
				if (angka[j] < angka[temporary]) 
					temporary = j;
			int nomer = angka[temporary];
			angka[temporary] = angka[i];
			angka[i] = nomer;
		}
	}
	
	public static void descendingSelectionSort(int[] angka) {
		int a = angka.length;
		for (int i = 0; i < a-1; i++) {
			int temporary = i;
			for (int j = (i + 1); j < a; j++ ) 
				if (angka[j] > angka[temporary]) 
					temporary = j;
			int nomer = angka[temporary];
			angka[temporary] = angka[i];
			angka[i] = nomer;
		}
	}
	

}
