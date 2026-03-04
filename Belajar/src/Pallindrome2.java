
public class Pallindrome2 {
	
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
	
	public static boolean fungsiPalindrome(int[] words) {
		//boolean isPallindrome = true;
		for (int i = 0; i <= (words.length / 2); i++ ) {
			if (words[i] != words[(words.length - 1)-i]) {
				return false;
			}
		}
		return true;
	}
	
	public static boolean fungsiPalindrome(int num) {
		String str1 = Integer.toString(num);
		for (int i = 0; i <= (str1.length() / 2); i++) {
			//String str2 = Integer.toString(num);
			char c1 = str1.charAt(i);
			char c2 = str1.charAt((str1.length()-1)-i);
			//jika tidak equal tambahkan tanda seru di depannya
			if (c1 != c2) {
				return false;
			}
		}
		return true;
	}
	
	
	public static String arrayToString(int[] numbers) {
		StringBuffer sb = new StringBuffer();
		sb.append("[");
		for (int i = 0; i < numbers.length; i++) {
			sb.append(numbers[i]);
			if (i < numbers.length - 1) {
				sb.append(", ");
			}
		}
		sb.append("]");
		return sb.toString();
	}
	
	public static boolean fungsiPalindrome2(int nums) {
		int revnum = 0;
		int orinum = nums;
		while (nums > 0) {
			int sisa = nums - (nums/10) *10;
			nums /= 10;
			revnum = (revnum + sisa) * 10;
		}
		revnum /= 10; // to remove 0 in the last digit
		return orinum == revnum;
	}
	

	public static void main(String[] args) {
		String str1 = "kasurrusak";
		String str2 = "ayahibu";
		int[] nums1 = {1,2,3,2,1};
		int[] nums2 = {1,2,3,4,5,6};
		int numA = 12321;
		int numB = 12345;
		//pengganti if else pada satu case
		System.out.println(arrayToString(nums1) + (fungsiPalindrome(nums1) ? " adalah pallindrome" : " bukan pallindrome"));
		System.out.println(arrayToString(nums2) + (fungsiPalindrome(nums2) ? " adalah pallindrome" : " bukan pallindrome"));
		System.out.println(str1 + (fungsiPalindrome(str1) ? " adalah pallindrome" : " bukan pallindrome"));
		System.out.println(str2 + (fungsiPalindrome(str2) ? " adalah pallindrome" : " bukan pallindrome"));
		System.out.println(numA + (fungsiPalindrome(numA) ? " adalah pallindrome" : " bukan pallindrome"));
		System.out.println(numB + (fungsiPalindrome(numB) ? " adalah pallindrome" : " bukan pallindrome"));
		System.out.println(numA + (fungsiPalindrome2(numA) ? " adalah pallindrome" : " bukan pallindrome"));
		System.out.println(numB + (fungsiPalindrome2(numB) ? " adalah pallindrome" : " bukan pallindrome"));
		
//		if (fungsiPalindrome(nums1) == true) {
//			System.out.println(arrayToString(nums1) + " adalah pallindrome");
//		}
//		else {
//			System.out.println(arrayToString(nums1) + " bukan pallindrome");
//		}
//		if (fungsiPalindrome(nums2) == true) {
//			System.out.println(arrayToString(nums2)+ " adalah pallindrome");
//		}
//		else {
//			System.out.println(arrayToString(nums2) + " bukan pallindrome");
//		}
//		if (fungsiPalindrome(str1) == true) {
//			System.out.println(str1 + " adalah pallindrome");
//		}
//		else {
//			System.out.println(str1 + " bukan pallindrome");
//		}
//		if (fungsiPalindrome(str2) == true) {
//			System.out.println(str2 + " adalah pallindrome");
//		}
//		else {
//			System.out.println(str2 + " bukan pallindrome");
//		}

		
//		System.out.println(arrayToString(nums1));
//		System.out.println(fungsiPalindrome(nums1));
//		System.out.println(fungsiPalindrome(nums2));
//		System.out.println();
//		System.out.println(fungsiPalindrome(str1));
//		System.out.println(fungsiPalindrome(str2));
	}

}
