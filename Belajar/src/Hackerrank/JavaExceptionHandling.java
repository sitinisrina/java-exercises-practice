//package Hackerrank;
//import java.util.Scanner;
//
//public class MyKalkulator {
//	
//	public static long power(int n, int p) throws Exception {		
//        if (n < 0 || p < 0) {
//            throw new Exception("n or p should not be negative.");
//        } 
//        else if (n == 0 && p == 0) {
//            throw new Exception("n and p should not be zero.");
//        } 
//        else {
//            return (long) Math.pow(n, p);
//        }	
//	}
//}
//
//public class JavaExceptionHandling {
//    static MyKalkulator my_calculator = new MyKalkulator();
//    public static final Scanner in = new Scanner(System.in);
//    
//    public static void main(String[] args) {
//        while (in .hasNextInt()) {
//            int n = in .nextInt();
//            int p = in .nextInt();
//            
//            try {
//                System.out.println(my_calculator.power(n, p));
//            } catch (Exception e) {
//                System.out.println(e);
//            }
//        }
//    }
//
//}
