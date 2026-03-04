
public class Anjing {
	private int weight; 
	private int colour;
	private String name;
	
	public void bersuara() {
		System.out.println("guk guk");
	}

	private Anjing() {
		System.out.println("Constructor default");
	}
	
	public Anjing(int weight, int colour, String name) {
		this.weight = weight;
		this.colour = colour;
		this.name = name;
	}
	
	public int getWeight() {
		return weight;
	}
	
	public int getColour() {
		return colour;
	}
	
	public String getName() {
		return name;
	}
}
