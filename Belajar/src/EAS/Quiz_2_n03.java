package EAS;
import java.util.Scanner;
public class Quiz_2_n03 {
	

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Masukkan lintang koordinat 1: ");
		double x1 = Math.toRadians(scan.nextDouble());
		System.out.print("Masukkan bujur koordinat 1: ");
		double y1 = Math.toRadians(scan.nextDouble());
		System.out.print("Masukkan garis lintang koordinat 2: ");
		double x2 = Math.toRadians(scan.nextDouble());
		System.out.print("Masukkan bujur koordinat 2: ");
		double y2 = Math.toRadians(scan.nextDouble());
		scan.close();
		

		System.out.println("Jarak antara titik-titik tersebut  adalah: " + rad(x1, y1, x2, y2));
	}
	public static double rad(double x1, double y1, double x2, double y2) {
		double radius = 6371.01;
		//𝑑 = 𝑟𝑎𝑑𝑖𝑢𝑠 ∗ 𝑎𝑟𝑐𝑐𝑜𝑠(𝑠𝑖𝑛(𝑥1) ∗ 𝑠𝑖𝑛(𝑥2) + 𝑐𝑜𝑠(𝑥1) ∗ 𝑐𝑜𝑠(𝑥2) ∗ 𝑐𝑜𝑠(𝑦1 − 𝑦2))
		double radi = radius * Math.acos(Math.sin(x1) * Math.sin(x2)+ Math.cos(x1) * Math.cos(x2) * Math.cos(y1 - y2));
		return radi;
	}

}
