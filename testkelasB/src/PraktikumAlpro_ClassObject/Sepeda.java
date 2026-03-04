package PraktikumAlpro_ClassObject;

public class Sepeda extends Kendaraan{
	
	public Sepeda(String merek, int roda, String plat) {
		super(merek, roda, plat);
	}
	
	public void berbahanBakar(){
		System.out.println("Sistem Manual(mengayuh)");
	}


}
