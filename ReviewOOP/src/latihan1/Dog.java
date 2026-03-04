package latihan1;

public class Dog extends Mammals implements ICircus{
	
	public Dog(String name, int weight) {
		super(name, weight);
	}

	public void circusShow() {
		System.out.println("Circus Show");
	}
	
	public void bersuara() {
		System.out.print(" - menggonggong");
	}


}
