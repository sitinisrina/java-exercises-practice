package PraktikumAlpro2;
import java.util.Scanner;
public class TugasLaprak2 {

	public static void main(String[] args) {
		//Memasukkan inputan
		Scanner input = new Scanner(System.in);
		System.out.print("Enter value of a: ");
		double a = input.nextDouble();
		System.out.print("Enter value of b: ");
		double b = input.nextDouble();
		if(b >= 1.0) {
			System.out.println("the value of b must be lower than 1");
			return;
		}
		System.out.print("Enter the upper limit of the interval: ");
		final int UPPER_INTERVAL = input.nextInt();
		System.out.print("Enter the lower limit of the interval: ");
		final int LOWER_INTERVAL = input.nextInt();
		input.close();
		if(UPPER_INTERVAL <= LOWER_INTERVAL) {
			System.out.println("Upper limit must be greater than lower");
			return;
		}
		//Memanggil method yang nge-print array
		double[] series = generateArray(a, b, UPPER_INTERVAL, LOWER_INTERVAL);
		printArray(UPPER_INTERVAL, LOWER_INTERVAL, series);
		
		//mencari nilai B
		int index = binarySearch(series, b);
        if (index != -1)
        	System.out.println("Element found at index: " + index);
	    else
	        System.out.println("Element "+ b +" not found in the array.");
	}
	
	public static void printArray(int upper, int lower, double[] deret) {
		int counter = 0;
		for(int x = lower; x <= upper; x++) {
			if(x != 0) {
				System.out.printf("f(%d) = %.4f\n", x, deret[counter++]);
			}
		}
		
	}
		
	public static double[] generateArray(double a, double b, int upper, int lower) {
		int length = upper - lower;
		if(lower > 0 || upper < 0) {
			length += 1;
		}
		double[] deret = new double[length];
		double rumus = 0;
		int index = 0;
		for(int x = lower; x <= upper; x++) {
			if(x != 0) {
				rumus = (a * x) + b;
				deret[index++] = rumus;
			}			
		}
		return deret;
	}

	public static int binarySearch(double[] arr, double target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target)
                return mid;
            if (arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }
}


