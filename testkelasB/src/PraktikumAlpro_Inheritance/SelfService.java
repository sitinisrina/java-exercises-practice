package PraktikumAlpro_Inheritance;

public class SelfService extends Restoran {

	public SelfService(String nama_resto, String jenis_makanan) {
		super(nama_resto, jenis_makanan);
	}
	
	public void Pelayanan() {
		System.out.println("Pelayanan: Mengambil Sendiri");
	}
	
	public void Porsi() {
		System.out.println();
	}
}
