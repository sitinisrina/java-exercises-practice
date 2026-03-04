package EAS;
import java.util.Scanner;
public class Quiz_2_no2 {
	public static int angka(int n) {
		int satuan, puluhan, hasil;
		satuan = n % 10;
		puluhan = n / 10;
		hasil = satuan + puluhan;
		return hasil;
	}

	public static void main(String[] args) {
		Scanner inp = new Scanner(System.in);
		System.out.print("Bilangan bulat : " );
		int bil = inp.nextInt();
		inp.close();
		System.out.println("Jumlah digitnya adalah: " + angka(bil));
	}
}
