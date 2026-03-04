package PraktikumAlpro_Inheritance;

public class OrdinaryFood extends RegularService {
	
	public OrdinaryFood(String nama_resto, String jenis_makanan) {
		super(nama_resto, jenis_makanan);
	}
	
	public void Pelayanan() {
		System.out.println("Pelayanan: Diantarkan Petugas");
	}

	public void WaktuPenyajian() {
		System.out.println("waktu Saji: > 5 menit");
	}


}
