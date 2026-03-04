//demonstrating abstraction where we hide the implementations details and 
//exposing only necessary information

public class Kucing {
	//we hide these attributes by setting the access modifier to private
	private int weight; 
	private int colour;
	private String name;
	
	private Kucing() {
		//default constructor dibuat private agar tidak bisa digunakan orang lain
		System.out.println("sebuah objek kucing baru saja di-create dengan default constructor");		
	}
	
	public Kucing(String name, int weight, int colour) {
		this.name = name;
		this.weight = weight;
		this.colour = colour;
	}
	
	public void bersuara() {
		System.out.println("ngeeong");
	}

	//Method getter dan setter
	public String getName() {
		return name;
	}
	
	public int getWeight() {
		return weight;
	}
	
	public void setWeight(int weight) {
		this.weight = weight;
	}
	
	public int getColour() {
		return colour;
	}
	

}
