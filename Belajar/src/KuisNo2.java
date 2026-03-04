
public class KuisNo2 {

	public static void main(String[] args) {
		String S = "Kasur NababaN rusaK";
		System.out.println("'" + S + "'" + (fungsiPalindrome(S) ? " adalah pallindrome" : " bukan pallindrome"));		
	}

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

}
