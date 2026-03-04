

public class array2 {
	
	public static void bubbleSort(int[] nums) {
		int n = nums.length;
		int temp = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 1; j < (n-i); j++) {
				if (nums[j-1] > nums[j]) {
					temp = nums[j-1];
					nums[j-1] = nums[j];
					nums[j] = temp;
				}
			}
		}
	}
	
	public static void loopInLoop() {
		for (int i = 1; i <= 5; i++) {
			System.out.println(i);
			for (int j = 5; j >= i; j--) {
				System.out.println("    " + j);
			}
		}
	}
	
	public static void main(String args[]) {
		loopInLoop();
/*		int[] angka = new int[10];
		for (int i = 0; i <10; i++) {
			angka[i] = (int)(Math.random()*100);
		}
		System.out.println("Array before bubble sort");
		for (int i = 0; i < angka.length; i++) {
			System.out.print(angka[i] + " ");
		}
		System.out.println();
		System.out.println();
		System.out.println("Array after bubble sort");
		bubbleSort(angka);
		for (int i = 0; i < angka.length; i++) {
			System.out.print(angka[i] + " ");
		}*/
	}
	
	

}
