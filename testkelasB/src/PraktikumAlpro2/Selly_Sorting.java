package PraktikumAlpro2;

import java.util.Arrays;
import java.util.Scanner;
public class Selly_Sorting {
	
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);       
        System.out.print("input panjang array: ");
        int length = scanner.nextInt();
        int[] nomoracak = new int[length];
        for (int i = 0; i < nomoracak.length; i++) {
            nomoracak[i] = (int) (Math.random() * 100) + 1; 
        scanner.close();
        Arrays.sort(nomoracak);
        double median = menghitungMedian(nomoracak);
        double mean = menghitungMean(nomoracak);
        
        System.out.println("Sorted array: " + Arrays.toString(nomoracak));
        System.out.println("Median: " + median);
        System.out.println("Mean: " + mean);
        }
	}
    
    public static double menghitungMedian(int[] array){
        int length = array.length;
        if (length % 2 == 0) {
            return (array[length / 2 - 1] + array[length / 2]) / 2.0;
        }
        return array[length / 2];
   	}   
        

     public static double menghitungMean(int[] array) {
        double sum = 0;
        for (int num : array) {
            sum += num;
        }
        return (double) sum / array.length;
     }
}