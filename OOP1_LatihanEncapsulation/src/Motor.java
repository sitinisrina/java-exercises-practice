
public class Motor {
	public int colour;
	public String merek;
	public int roda;
	
	public void berbahanBakar() {
		System.out.print("pertalite - ");
	}
	
	public Motor() {
		System.out.println("Sebuah objek motor baru saja di create dengan deafult constructor");
	}
	
	public Motor(String merk) {
		merek = merk;
	}

}
