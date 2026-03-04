
public class ReviewInsertionSort {
//Insertion sort membaca angkanya satu-satu dan apabila ada angka yg lebih kecil dari sebelumnya akan langsung
//dipindahkan ke posisi dimana dia terurut dari kecil hingga besar
	public static void main(String[] args) {
		System.out.println("Angka sebelum Insertion Sort: ");
		int nums[] = new int[10];
		for(int i = 1; i < nums.length; i++) {
			nums[i] = (int)(Math.random() * 100);
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println("\n");
		System.out.println("Angka setelah Ascending");
		ascendingInsertionSort(nums);
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print(", ");
			}
		}	
		System.out.println("\nAngka setelah Descending");
		descendingInsertSort(nums);
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print(", ");
			}
		}	
	}
	
	public static void ascendingInsertionSort (int[] angka) {
		for (int i = 1; i < angka.length; ++i) {
			int key = angka[i];
			int j = i - 1;
			while (j >= 0 && angka[j] > key) {
				angka[j + 1] = angka[j];
				j = j-1;
			}
			angka[j + 1] = key;
		}		
	}
	
	public static void descendingInsertSort(int[] numbers) {
		for (int i = 1; i < numbers.length; ++i) {
			int key = numbers[i];
			int j = i - 1;
			while (j >= 0 && numbers[j] < key) {
				numbers[j + 1] = numbers[j];
				j = j-1;
			}
			numbers[j + 1] = key;
		}
	}
}
