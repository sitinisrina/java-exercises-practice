public class MergeSortLogic {

    public static void mergeSortAscending(int[] data) {
        if (data == null || data.length <= 1) return;
        int[] temp = new int[data.length];
        mergeSortAsc(data, temp, 0, data.length - 1);
    }

    private static void mergeSortAsc(int[] data, int[] temp, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSortAsc(data, temp, left, mid);
        mergeSortAsc(data, temp, mid + 1, right);
        mergeAsc(data, temp, left, mid, right);
    }

    private static void mergeAsc(int[] data, int[] temp, int left, int mid, int right) {
        for (int i = left; i <= right; i++) {
            temp[i] = data[i];
        }
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (temp[i] <= temp[j]) {
                data[k++] = temp[i++];
            } else {
                data[k++] = temp[j++];
            }
        }
        while (i <= mid) {
            data[k++] = temp[i++];
        }
    }

    public static void mergeSortDescending(int[] data) {
        if (data == null || data.length <= 1) return;
        int[] temp = new int[data.length];
        mergeSortDesc(data, temp, 0, data.length - 1);
    }

    private static void mergeSortDesc(int[] data, int[] temp, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSortDesc(data, temp, left, mid);
        mergeSortDesc(data, temp, mid + 1, right);
        mergeDesc(data, temp, left, mid, right);
    }

    private static void mergeDesc(int[] data, int[] temp, int left, int mid, int right) {
        for (int i = left; i <= right; i++) {
            temp[i] = data[i];
        }
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (temp[i] >= temp[j]) {      // descending
                data[k++] = temp[i++];
            } else {
                data[k++] = temp[j++];
            }
        }
        while (i <= mid) {
            data[k++] = temp[i++];
        }
    }
}
