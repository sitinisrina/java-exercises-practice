
public class Palindrome {
	//public static void fungsiPalindrom (String  word) {
	public static void fungsiPalindrom (byte[] word) {
		boolean isPalindrome = true;
		for (int i = 0; i < word.length; i++) {
			//if(word.charAt(i) != word.charAt(word.length()-1)-i) {
			if(word[i] != word[(word.length-1)-i]) {
				isPalindrome = false;
				System.out.println(word + " bukan palindrome");
				break;
			}
		}
		if(isPalindrome) {
			System.out.println(word + " adalah palindrome");
		}
	}

	public static void main(String[] args) {
		byte[] nums = {1,2,3,2,1};
		fungsiPalindrom(nums);
	}

}
