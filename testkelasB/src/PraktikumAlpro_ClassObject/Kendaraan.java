package PraktikumAlpro_ClassObject;

public class Kendaraan {
	private int roda;
	private String plat;
	private String merek;
		
	public Kendaraan(String merek, int roda, String plat) {
		this.merek = merek;
		this.roda = roda;
		this.plat = plat;
	}
	
	public void berbahanBakar(){
		System.out.println();
	}

	public String getMerek() {
		return merek;
	}
	
	public int getRoda() {
		return roda;
	}
	
	public String getPlat() {
		return plat;
	}
}
