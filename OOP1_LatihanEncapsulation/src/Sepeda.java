
public class Sepeda {
	public int colour;
	public String merek;
	public int roda;
	
	public void berbahanBakar() {
		System.out.print("tidak ada - ");
	}
	
	public Sepeda() {
		System.out.println("Sebuah objek sepeda baru saja di create dengan deafult constructor");
	}
	
	public Sepeda(String merk) {
		merek = merk;
	}

}
