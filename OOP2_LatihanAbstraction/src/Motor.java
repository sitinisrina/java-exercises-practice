
public class Motor {
	private int colour;
	private String merek;
	private int roda;
	
	public void berbahanBakar() {
		System.out.print("pertalite - ");
	}
	
	public Motor() {
		System.out.println("Sebuah objek motor baru saja di create dengan deafult constructor");
	}
	
	public Motor(String merek, int colour, int roda) {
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
