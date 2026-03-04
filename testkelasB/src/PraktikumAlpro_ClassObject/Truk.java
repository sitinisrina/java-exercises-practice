package PraktikumAlpro_ClassObject;

public class Truk extends Kendaraan{
	
	public Truk(String merek, int roda, String plat) {
		super(merek, roda, plat);
	}
	
	public void berbahanBakar(){
		System.out.println("Mesin Diesel");
	}
}
