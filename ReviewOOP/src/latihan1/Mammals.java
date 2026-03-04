package latihan1;

public class Mammals extends Animal{

	public Mammals(String name, int weight) {
	//	super(name, weight);
		super(name);
		//System.out.println("paramterize constructor from class mammals named: " + name);
	}
	
	public Mammals() {
		super("");
		//System.out.println("default constructor class mammals");
	}

	public void menyusui() {
		System.out.println("Menyusui anaknya");
	}
}
