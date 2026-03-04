package PraktikumAlpro2;

public class Aknina_LinearSearch {    

	public static void main(String[] args) {
        int[] arr = {6,7,3,11,45};
        int key = 30;
        int result = linearSearch(arr, key);
        
        if (result != 0) {
            System.out.println("Elemen ditemukan pada index " + result);
        } else {
            System.out.println("Elemen tidak ditemukan dalam array");
        }
    }
    
	
    public static int linearSearch(int[] arr, int key) {
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == key) {
                return i;
            }
        }
        return 0;
    }

}
