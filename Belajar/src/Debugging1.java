
public class Debugging1 {

	public static int kuadrat(int x) {
		int result = x * x;
		return result;
	}
	
	public static int kubik(int x) {
		int result = x * x * x;
		return result;
	}
	
	public static void main(String[] args) {
		int i = 9;
		while (i < 11) {
			i++;
//			int j = 9;
//			int k = j * j;
		}
		
		if (i >= 11) {
			int hasil = kuadrat(i);
			System.out.println(hasil);
		}
		else {
			int hasil = kubik(i);
			System.out.println(hasil);
		}
		
	}

}
