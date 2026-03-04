package Hackerrank;
import java.util.*;

public class _10Hackerrank {
	public static boolean fungsiPalindrome(String words) {
		for (int i = 0; i <= (words.length() / 2); i++) {
			char c1 = words.charAt(i);
			char c2 = words.charAt((words.length()-1)-i);
			if(c1 != c2) {
				return false;
			}
		}
		return true;
	}


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("");
		String A = sc.next();
		sc.close();
        
		System.out.println(fungsiPalindrome(A) ? "Yes" : "No");

	}

}
