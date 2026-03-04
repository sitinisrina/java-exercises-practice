//demonstrating encapsulation where we combine attributes and behavior into one class

public class Kucing {
	//definition of class attributes
	public static String className = "Kucing";
	
	//definition of object attributes 
	public int weight; 
	public int colour;
	public String nama;
	
	//definition of behavior in the form of function/procedure 
	//in a java class it is called method
	
	public Kucing() {
		//sebuah constructor: sebuah method khusus yang dipanggil ketika objek di-create
		//ciri-cirinya bernama sama dengan nama kelasnya dan tanpa return value
		System.out.println("sebuah objek kucing baru saja di-create dengan default constructor");
		//constructor tanpa parameter disebut default constructor
		
	}
	
	public Kucing(String name) {
		nama = name;
	}
	
	public void bersuara() {
		System.out.println("ngeeong");
	}
	
	//sample of static method belong to a class
	public static void main(String[] args) {
		System.out.println("fungsi main di kelas kucing ");
		Kucing kara = new Kucing("Cara");
		System.out.println("Barusan ada " + kara.nama);
				
	}

}
