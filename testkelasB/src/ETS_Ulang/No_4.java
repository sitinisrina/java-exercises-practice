package ETS_Ulang;

public class No_4 {
	
    public static void findThreeLargest_InsertionSort(int[] arr) {
        int largest1 = Integer.MIN_VALUE;
        int largest2 = Integer.MIN_VALUE;
        int largest3 = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest1) {
                largest3 = largest2;
                largest2 = largest1;
                largest1 = num;
            } else if (num > largest2 && num != largest1) {
                largest3 = largest2;
                largest2 = num;
            } else if (num > largest3 && num != largest2 && num != largest1) {
                largest3 = num;
            }
        }

        System.out.println("Three largest elements with Insertion Sort:");
        System.out.println(largest1);
        System.out.println(largest2);
        System.out.println(largest3);
    }

    public static void findThreeLargest_SelectionSort(int[] arr) {
    	int n = arr.length;
        int largest1 = Integer.MIN_VALUE;
        int largest2 = Integer.MIN_VALUE;
        int largest3 = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++) {
        	int largestIndex = i;
        	for(int j = i + 1; j < n; j++) {
        		if(arr[j] > arr[largestIndex]) {
        			largestIndex = j;
        		}
        	}
        	if(arr[largestIndex] > largest1) {
        		largest3 = largest2;
        		largest2 = largest1;
        		largest1 = arr[largestIndex];
        	} else if(arr[largestIndex] > largest2 && arr[largestIndex] < largest1) {
        		largest3 = largest2;
        		largest2 = arr[largestIndex];
        	} else if(arr[largestIndex] > largest3 && arr[largestIndex] < largest2) {
        		largest3 = arr[largestIndex];
        	}
        	int temp = arr[i];
        	arr[i] = arr[largestIndex];
        	arr[largestIndex] = temp;
        }
        
        System.out.println("Three largest elements with Selection Sort:");
        System.out.println(largest1);
        System.out.println(largest2);
        System.out.println(largest3);
    }
	
	
	public static void main(String[] args) {
		int[] arr = {6,4,3,1,8,2,5};
		findThreeLargest_InsertionSort(arr);
		System.out.println();
		findThreeLargest_SelectionSort(arr);
	}
}
