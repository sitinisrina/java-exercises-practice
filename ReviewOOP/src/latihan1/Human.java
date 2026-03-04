package latihan1;

public class Human extends Mammals implements ICircus{
	
	public Human(String name, int weight) {
		super(name, weight);
		//System.out.println("paramterize constructor from class Human named: " + name);
		
	}
	
	public Human() {
		System.out.println("Default constructor class human");
	}

	public void circusShow() {
		System.out.println("Circus show");
	}
}
