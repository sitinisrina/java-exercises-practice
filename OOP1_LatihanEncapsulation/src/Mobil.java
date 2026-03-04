
public class Mobil {
	public int colour;
	public String merek;
	public int roda;
	
	public void berbahanBakar() {
		System.out.print("pertamina - ");
	}
	
	public Mobil() {
		System.out.println("Sebuah objek mobil baru saja di create dengan deafult constructor");
	}
	
	public Mobil(String merk) {
		merek = merk;
	}
}
