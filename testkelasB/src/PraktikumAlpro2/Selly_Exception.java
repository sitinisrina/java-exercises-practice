package PraktikumAlpro2;
import java.util.Scanner;

public class Selly_Exception {
	
    public static void insertElement(int[] arr, int index, int value) {
    	int n = arr.length - 1;
    	for(int i = n; i > index;i--) {
    		arr[i] = arr[i-1];
    	}
    	arr[index] = value;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan panjang array: ");
            int length = input.nextInt();
            int[] array = new int[length];

            System.out.println("Masukkan elemen-elemen array:");
            for (int i = 0; i < length; i++) {
                array[i] = input.nextInt();
            }

            System.out.print("Masukkan indeks yang ingin disisipkan: ");
            int index = input.nextInt();
            if (index < 0 || index >= length) {
                throw new IndexOutOfBoundsException("Index out of Bounds!");
            }

            System.out.print("Masukkan nilai yang ingin disisipkan: ");
            int value = input.nextInt();

            insertElement(array, index, value);

            System.out.println("Array setelah penyisipan:");
            for (int nums : array) {
                System.out.print(nums + " ");
            }
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}

