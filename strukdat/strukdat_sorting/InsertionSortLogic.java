public class InsertionSortLogic {

    // ================= ALGORITMA SORT =================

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

    // ================= HELPER ARRAY =================

    public static int[] copyArray(int[] arr) {
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        return copy;
    }

    // ================= CETAK ARRAY KE STRING =================

    public static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static String arraySampleToString(int[] arr, int prefixCount, int suffixCount) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        int n = arr.length;

        if (n == 0) {
            sb.append("]");
            return sb.toString();
        }

        if (n <= prefixCount + suffixCount) {
            for (int i = 0; i < n; i++) {
                sb.append(arr[i]);
                if (i < n - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }

        // prefix
        for (int i = 0; i < prefixCount; i++) {
            sb.append(arr[i]);
            sb.append(", ");
        }

        sb.append("..., ");

        // suffix
        for (int i = n - suffixCount; i < n; i++) {
            sb.append(arr[i]);
            if (i < n - 1) {
                sb.append(", ");
            }
        }

        sb.append("]");
        return sb.toString();
    }

    // ================= TEST CASE DALAM BENTUK STRING =================
    // ascending == true  -> sort ascending
    // ascending == false -> sort descending

    public static String runTestCase(String name, int[] data, boolean ascending) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== Test Case: ").append(name).append(" =====\n");
        sb.append("Original          : ").append(arrayToString(data)).append("\n");

        int[] arr = copyArray(data);

        if (ascending) {
            ascendingInsertSort(arr);
            sb.append("After Ascending   : ").append(arrayToString(arr)).append("\n");
        } else {
            descendingInsertSort(arr);
            sb.append("After Descending  : ").append(arrayToString(arr)).append("\n");
        }

        sb.append("\n");
        return sb.toString();
    }

    public static String runPerformanceTest(int n, boolean ascending) {
        StringBuilder sb = new StringBuilder();

        int[] nums = new int[n];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = (int) (Math.random() * 100000);
        }

        int[] original = copyArray(nums);

        long startTime = System.nanoTime();
        if (ascending) {
            ascendingInsertSort(nums);
        } else {
            descendingInsertSort(nums);
        }
        long endTime = System.nanoTime();

        sb.append("===== Performance Test =====\n");
        sb.append("Array size n      : ").append(n).append("\n");
        sb.append("Sort order        : ").append(ascending ? "Ascending" : "Descending").append("\n");
        sb.append("Sample before sort: ")
          .append(arraySampleToString(original, 5, 5)).append("\n");
        sb.append("Sample after sort : ")
          .append(arraySampleToString(nums, 5, 5)).append("\n");
        sb.append("Execution time(ns): ").append(endTime - startTime).append("\n\n");

        return sb.toString();
    }

    // ================= DATA TEST DEFAULT =================

    public static int[] getRandomCase() {
        return new int[]{5, 2, 10, 1, 5, 6, 7};
    }

    public static int[] getAlreadySortedCase() {
        return new int[]{1, 2, 3, 4, 5};
    }

    public static int[] getReverseSortedCase() {
        return new int[]{5, 4, 3, 2, 1};
    }

    public static int[] getAllDuplicatesCase() {
        return new int[]{7, 7, 7, 7};
    }

    public static int[] getSingleElementCase() {
        return new int[]{42};
    }

    public static int[] getEmptyCase() {
        return new int[]{};
    }

    public static int[] getWithNegativeNumbersCase() {
        return new int[]{-3, 10, 0, -1, 5};
    }
}
