package PraktikumAlpro2;
import java.util.Scanner;
public class Bocil_Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan jumlah deret Fibonacci (minimal 20): ");
        int jumlah = scanner.nextInt();
        if (jumlah < 20) {
            System.out.println("Input tidak valid. Harus lebih dari atau sama dengan 20.");
            return;
        }
        tampilkanFibonacci(jumlah);
    }
    private static void tampilkanFibonacci(int jumlah) {
    int n1 = 0, n2 = 1;
    System.out.print("Deret Fibonacci: ");
    for (int i = 1; i <= jumlah; i++) {
        System.out.print(n2 + " ");
       
        int sum = n1 + n2;
        n1 = n2;
        n2 = sum;
    }
    }
}