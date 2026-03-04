package PraktikumAlpro2;

public class Sully_BinarySearch {
	
    public static void main(String[] args) {
    	char[] a = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i'};
        char targetCharacter = 'c';
        int resultIndex = binarySearch(a, targetCharacter);

        if (resultIndex != -1) 
            System.out.println("Karakter '" + targetCharacter + "' ditemukan di posisi " + resultIndex + ".");
        else 
        	System.out.println("Karakter '" + targetCharacter + "' tidak ditemukan dalam array.");
        }

    public static int binarySearch(char[] arr, char target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            char midValue = arr[mid];

            if (midValue == target) {
                return mid + 1;
            } else if (midValue < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1; 
	    }

}

