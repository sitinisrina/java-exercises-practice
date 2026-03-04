package PraktikumAlpro2;
public class Aknina_BinarySearch {
    
    public static int binarySearch(char[] arr, char key) {
        int left = 0;
        int right = arr.length - 1;
       
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == key) {
                return mid + 1;
            }
            if (arr[mid] < key) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
        char[] arr = {'a','b','c'};
        char key = 'c';
        int result = binarySearch(arr, key);

        if (result != -1) {
            System.out.println("Element ditemukan pada urutan ke " + result);
        } else {
            System.out.println("Element tidak ditemukan pada array");
        }
    }
}
