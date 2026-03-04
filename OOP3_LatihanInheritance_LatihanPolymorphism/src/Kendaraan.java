
public abstract class Kendaraan /*extends Object*/ {
	private int colour;
	private String merek;
	private int roda;
	
	public void berbahanBakar() {
		System.out.print("pertamina - ");
	}
	
	public Kendaraan() {
		System.out.println("Sebuah objek kendaraan baru saja di create dengan deafult constructor");
	}
	
	public Kendaraan(String merek, int colour, int roda) {
		this.merek = merek;
		this.colour = colour;
		this.roda = roda;
	}
	
	public String getMerek() {
		return merek;
	}
	
	public int getColour() {
		return colour;
	}
	
	public int getRoda() {
		return roda;
	}
	
	public void setColour(int colour) {
		this.colour = colour; 
	}


	
}
