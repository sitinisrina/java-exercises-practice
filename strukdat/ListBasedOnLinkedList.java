import java.util.LinkedList;
import java.util.Scanner;

public class ListBasedOnLinkedList {
    public static void main(String[] args) {
        //Inisialisasi LinkedList bertipe Integer
        LinkedList<Integer> linklist = new LinkedList<>();

        //Insialisasi Scanner untuk input elemen linklist dari user
        Scanner scan = new Scanner(System.in);

        // Input jumlah elemen yang mau ditambahkan
        System.out.print("How many elements do you want to input? ");
        int sum = scan.nextInt();

        // Loop sesuai sum input
        System.out.println("Enter " + sum + " element:");
        for (int i = 0; i < sum; i++) {
            int value = scan.nextInt();
            linklist.add(value);
        }

        //Memberi input elemen awal dan akhir
        System.out.println("Input first elemen: ");
        linklist.addFirst(scan.nextInt());
        System.out.println("Input last elemen: ");
        linklist.addLast(scan.nextInt());

        // Print hasil LinkedList
        System.out.println("Element LinkedList: " + linklist);

        scan.close();        
        
    }
    
}