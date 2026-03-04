package Hackerrank;
import java.util.*;

public class _03Hackerrank {

	public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        in.close();
        for(int i = 0; i < t; i++){
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();
            
            int sum = a;
            for (int q = 0; q < n; q++) {
            	int nextLine = (int)Math.pow(2, q)+ b;
            	sum = sum + nextLine;
            		System.out.printf("%q ", sum);
            }
            if (i < t-1) {
            	System.out.println();
            }
        }
        in.close();
	}

}
