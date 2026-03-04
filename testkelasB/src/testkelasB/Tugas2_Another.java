package testkelasB;
public class Tugas2_Another {

    // Main method for testing
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        int target1 = 11;
        int target2 = 8;

        // Sequential search
        int indexSequential = sequentialSearch(arr, target1);
        if (indexSequential != -1) {
            System.out.println("Sequential Search: Element " + target1 + " found at index " + indexSequential);
        } else {
            System.out.println("Sequential Search: Element " + target1 + " not found");
        }

        indexSequential = sequentialSearch(arr, target2);
        if (indexSequential != -1) {
            System.out.println("Sequential Search: Element " + target2 + " found at index " + indexSequential);
        } else {
            System.out.println("Sequential Search: Element " + target2 + " not found");
        }

        System.out.println("------------------------------------");
        
        // Binary search
        int indexBinary = binarySearch(arr, target1);
        if (indexBinary != -1) {
            System.out.println("Binary Search: Element " + target1 + " found at index " + indexBinary);
        } else {
            System.out.println("Binary Search: Element " + target1 + " not found");
        }

        indexBinary = binarySearch(arr, target2);
        if (indexBinary != -1) {
            System.out.println("Binary Search: Element " + target2 + " found at index " + indexBinary);
        } else {
            System.out.println("Binary Search: Element " + target2 + " not found");
        }
    }
    
    // Sequential search method
    public static int sequentialSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i; // Return index if found
            }
        }
        return -1; // Return -1 if not found
    }

    // Binary search method (array must be sorted)
    public static int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (array[mid] == target) {
                return mid; // Return index if found
            } else if (array[mid] < target) {
                left = mid + 1; // Continue searching in the right half
            } else {
                right = mid - 1; // Continue searching in the left half
            }
        }

        return -1; // Return -1 if not found
    }

}

