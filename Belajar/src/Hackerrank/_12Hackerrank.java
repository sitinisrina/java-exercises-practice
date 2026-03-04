package Hackerrank;
import java.util.*;
public class _12Hackerrank {

	public static void sorting(char[] nums) {
		int n = nums.length;
		char temporary = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 1; j < n; j++) {
				if (nums[j-1] > nums[j]) {
					temporary = nums[j-1];
					nums[j-1] = nums[j];
					nums[j] = temporary;
				}
			}
		}
	}


	public static boolean isAnagram(String a, String b) {
		   if(a.length()==b.length()){
		        char arra[]=new char[20];
		        char arrb[]=new char[20];
		        for(int c=0;c<a.length();c++){
		            arra[c]=Character.toUpperCase(a.charAt(c));
		            arrb[c]=Character.toUpperCase(b.charAt(c));
		        }
		        for(int i =0;i<a.length();i++){
		            for(int j=0;j<b.length();j++){

		                if(arra[i]==arrb[j]){
		                    arra[i]='0';
		                    arrb[j]='0';

		                if(i!=a.length()-1) break;

		                else if(i==(a.length()-1)){
		                        return true;
		                    }
		                }


		               }

		            }
		        }
		    return false;
		    }
		//ukur dulu panjang kedua character
//		String n1 = a.toLowerCase();
//		String n2 = b.toLowerCase();
//		if(n1.length() == n2.length()) {
//			char[] ch1 = n1.toCharArray();
//			char[] ch2 = n2.toCharArray();
//			sorting(ch1);
//			sorting(ch2);
//			return true;
//		} 
//		return false;
//	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String a = scan.next();
		String b = scan.next();
		scan.close();
		
		boolean ret = isAnagram(a, b);
		System.out.println(ret ? "Anagrams": "Not Anagrams");
	}

}
