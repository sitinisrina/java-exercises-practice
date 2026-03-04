package LatihanOOP_KelasB;

public class TestMain {

	public static void main(String[] args) {
		CLingkaran[] bangunan = new CLingkaran[2];
		bangunan[0] = new CLingkaran(3.7, "Merah");
		bangunan[1] = new CTabung(4.8, "Biru");
		
		
		for(int i = 0; i < bangunan.length; i++) {
			System.out.println(bangunan[i].getClass().getName() + " bewarna " + bangunan[i].getWarna() +" dengan jari-jari " + bangunan[i].getJari_jari() + " memiliki keliling " + bangunan[i].hitungKeliling(bangunan[i].getJari_jari()) + " dan luas " + bangunan[i].hitungLuas(bangunan[i].getJari_jari()) + " baru saja di-create" );
		}
	}

}
