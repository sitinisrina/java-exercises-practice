
public class Sepeda {
	private int colour;
	private String merek;
	private int roda;
	
	public void berbahanBakar() {
		System.out.print("tidak ada - ");
	}
	
	public Sepeda() {
		System.out.println("Sebuah objek sepeda baru saja di create dengan deafult constructor");
	}
	
	public Sepeda(String merek, int colour, int roda) {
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
