package PraktikumAlpro_ClassObject;

public class Motor extends Kendaraan{

	public Motor(String merek, int roda, String plat) {
		super(merek, roda, plat);
	}
	
	public void berbahanBakar(){
		System.out.println("Pertalite");
	}

}
