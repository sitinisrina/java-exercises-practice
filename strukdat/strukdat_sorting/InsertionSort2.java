public class InsertionSort2 {

    public static void ascendingInsertSort(int[] numbers) {
        for (int i = 1; i < numbers.length; ++i) {
            int key = numbers[i];
            int j = i - 1;
            while (j >= 0 && numbers[j] > key) {
                numbers[j + 1] = numbers[j];
                j = j - 1;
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
                j = j - 1;
            }
            numbers[j + 1] = key;
        }
    }

    public static void printArray(int[] arr, String label) {
        System.out.print(label + ": ");
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // Print hanya sebagian (awal & akhir) untuk array besar
    public static void printArraySample(int[] arr, String label, int prefixCount, int suffixCount) {
        System.out.print(label + ": ");
        System.out.print("[");

        int n = arr.length;

        if (n == 0) {
            // array kosong
            System.out.println("]");
            return;
        }

        if (n <= prefixCount + suffixCount) {
            // kalau pendek, print semua saja
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i]);
                if (i < n - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
            return;
        }

        // print prefix
        for (int i = 0; i < prefixCount; i++) {
            System.out.print(arr[i]);
            System.out.print(", ");
        }

        // ellipsis di tengah
        System.out.print("..., ");

        // print suffix
        for (int i = n - suffixCount; i < n; i++) {
            System.out.print(arr[i]);
            if (i < n - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }

    public static int[] copyArray(int[] arr) {
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        return copy;
    }

    public static boolean isSortedAscending(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSortedDescending(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static void runTestCase(String name, int[] data) {
        System.out.println("===== Test Case: " + name + " =====");
        printArray(data, "Original");

        // Ascending
        int[] asc = copyArray(data);
        ascendingInsertSort(asc);
        printArray(asc, "After Ascending Sort");
        System.out.println("Is sorted ascending? " + isSortedAscending(asc));

        // Descending
        int[] desc = copyArray(data);
        descendingInsertSort(desc);
        printArray(desc, "After Descending Sort");
        System.out.println("Is sorted descending? " + isSortedDescending(desc));

        System.out.println();
    }

    // Uji performa sederhana dengan data random
    public static void runPerformanceTest(int n) {
        int[] nums = new int[n];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = (int) (Math.random() * 100000);
        }

        // simpan copy sebelum sort buat ditampilkan contoh datanya
        int[] original = copyArray(nums);

        long startTime = System.nanoTime();
        ascendingInsertSort(nums);
        long endTime = System.nanoTime();

        System.out.println("===== Performance Test =====");
        System.out.println("Array size n = " + n);
        printArraySample(original, "Sample before sort", 5, 5);
        printArraySample(nums, "Sample after sort", 5, 5);
        System.out.println("Is sorted ascending? " + isSortedAscending(nums));
        System.out.println("Execution time (nanoseconds): " + (endTime - startTime));
        System.out.println();
    }

    public static void main(String[] args) {

        // Beberapa test case untuk menguji kebenaran program
        int[] caseRandom    = {5, 2, 9, 1, 5, 6};
        int[] caseSorted    = {1, 2, 3, 4, 5};
        int[] caseReverse   = {5, 4, 3, 2, 1};
        int[] caseDuplicate = {7, 7, 7, 7};
        int[] caseSingle    = {42};
        int[] caseEmpty     = {};
        int[] caseNegative  = {-3, 10, 0, -1, 5};

        runTestCase("Random", caseRandom);
        runTestCase("Already Sorted", caseSorted);
        runTestCase("Reverse Sorted", caseReverse);
        runTestCase("All Duplicates", caseDuplicate);
        runTestCase("Single Element", caseSingle);
        runTestCase("Empty Array", caseEmpty);
        runTestCase("With Negative Numbers", caseNegative);

        // Uji performa untuk data besar
        runPerformanceTest(10000);
    }
}
