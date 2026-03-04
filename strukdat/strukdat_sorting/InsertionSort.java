
public class InsertionSort {
	
	public static void ascendingInsertSort(int[] numbers) {
		for (int i = 1; i < numbers.length; ++i) {
			int key = numbers[i];
			int j = i - 1;
			while (j >= 0 && numbers[j] > key) {
				numbers[j + 1] = numbers[j];
				j = j-1;
			}
			numbers[j + 1] = key;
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
	public static void main(String[] args) {
		System.out.println("The Number Before Insertion Sort: ");
		int nums[] = new int[10];
		for (int i = 0; i < nums.length; i++) {
			nums[i] = (int) (Math.random()*100);
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println("\nThe Number After Ascending Insertion Sort: ");
		ascendingInsertSort(nums);
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println("\nThe Number After Descending Insertion Sort: ");
		descendingInsertSort(nums);
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i]);
			if (i < nums.length - 1) {
				System.out.print(", ");
			}
		}
	}

}
