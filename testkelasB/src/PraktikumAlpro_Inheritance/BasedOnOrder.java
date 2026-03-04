package PraktikumAlpro_Inheritance;

public class BasedOnOrder extends SelfService{
	
	public BasedOnOrder(String nama_resto, String jenis_makanan) {
		super(nama_resto, jenis_makanan);
	}
	
	public void Pelayanan() {
		System.out.println("Pelayanan: Mengambil Sendiri");
	}

	public void Porsi() {
		System.out.println("Porsi: Sesuai Order");
	}
}
