package PraktikumAlpro2;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;
public class TugasLaprak2_AnotherVersion {

	private static final double STEP = 0.1; 
	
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
	
	private static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    BigDecimal bd = new BigDecimal(Double.toString(value));
	    bd = bd.setScale(places, RoundingMode.HALF_UP);
	    return bd.doubleValue();
	}
	
	public static void printArray(int upper, int lower, double[] deret) {
		int counter = 0;
		for(double x = lower; x <= upper; x += STEP) {
			//Karena dia floating point, selalu ada selisih yang sangat kecil di belakangnya
			if(Math.abs(x - 0) > 0.000000001) { 
				System.out.printf("f(%.1f) = %.4f\n", x, deret[counter++]);
				if(counter > deret.length - 1)
					break;
				//System.out.println("f(" + x + ")= " + deret[counter++]);
			}
		}
		
	}
		
	public static double[] generateArray(double a, double b, int upper, int lower) {
		
		int length = (upper - lower) * (int)(1/STEP);
		if(lower > 0 || upper < 0) {
			length += 1;
		}
		double[] deret = new double[length];
		double rumus = 0;
		int index = 0;
		for(double x = lower; x <= upper; x += STEP) {
			if(x != 0.0) {
				rumus = (a * x) + b;
				deret[index++] = round(rumus, 4);
				if(index > deret.length -1)
					break;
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
                return mid + 1;
            if (arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }

}
