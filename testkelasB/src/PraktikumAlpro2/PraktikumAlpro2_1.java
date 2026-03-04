package PraktikumAlpro2;
import java.util.Scanner;
public class PraktikumAlpro2_1 {

	public static void main(String[] args) {
		//NO 1
		Scanner scan = new Scanner(System.in);
		int num = 6;
		int fact = faktorIal(num);
		System.out.println("factorial of "+ num + " is " + fact );
		
		//NO 2
		int suku = 10;
		int start = 1;
		for(int i = 0; i < suku; i++) {
			int nums = start + i * 2;
			System.out.print(nums);
			if(i < suku - 1) {
				System.out.print(", ");
			}
		}
	}
	
	public static int faktorIal(int nums) {
		int number = 1;
		if (nums == 0) {
			return 1;
		}
		for (int i = 1; i <= nums; i++) {
			number *= i;
		}
		return number;
	}

}
