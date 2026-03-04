package PraktikumAlpro2;

import java.util.Scanner;

public class Aknina_Arithmatic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input bilangan integer positif: ");
        int n = scanner.nextInt();

        generateArithmeticSeries(n);
    }

    public static void generateArithmeticSeries(int n) {
        System.out.print("Arithmetic Series: ");
        int term = 1;
        int diff = 2;
        for (int i = 0; i < n; i++) {
            System.out.print(term + ", ");
            term += diff;
            diff++;
        }
    }
}
