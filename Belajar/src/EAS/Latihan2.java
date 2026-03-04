package EAS;

public class Latihan2 {
	public static double cel_fah(double suhu) {
		return suhu * (9.0/5) + 32;
	}
	
	public static double fah_cel(double suhu) {
		return (5.0/9) * (suhu - 32);
	}

	public static void main(String[] args) {
		System.out.println("cel       fah"); 
		for (int c = 0; c <= 100; c += 10) {
			System.out.printf("%3d  %10.2f\n", c, cel_fah(c));
		}
		System.out.println("----------------------------------------");
		System.out.println("fah       cel");
		for (int f = 32; f <= 212; f += 10) {
			System.out.printf("%3d %10.3f\n", f, fah_cel(f));
		}
	}
}
