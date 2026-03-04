package ETS_Ulang;

public class No_3 {
	
	public static int findsqrt(int x) {
		int result = 0;
		if(x == 0 || x == 1) {
			return x;
		}
		int start = 1;
		int end = x;
		
		while(start <= end) {
			int middle = start + (end - start)/2;
			
			if(middle == x / middle) {
				return middle;
			} 
			
			if(middle < x / middle) {
				start = middle + 1;
				result = middle;
			}else {
				end = middle - 1;
			}
		}
		return result;
	}
	
	public static void main(String[] args) {
		for(int i = 0; i < 10; i++) {
			System.out.println("sqrt(" + i + ") = " + findsqrt(i));
		}
	}
}
