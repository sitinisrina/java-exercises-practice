

public class AllSorting {
	public static int bubbleSort(int number) {
		
		return number;
	}
	
	public static int insertionSort(int number) {
		
		return number;
	}
	
	public static int selectionSort(int number) {
		
		return number;
	}

	public static void main(String[] args) {
		int[] nums = new int[10];
		for(int i = 0; i < nums.length; i++) {
			nums[i] = (int) (Math.random() * 100);
			System.out.print(nums[i] + " ");
		}
	}

}
