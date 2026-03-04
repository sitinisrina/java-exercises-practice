package latihan1;

public class Snake extends Reptils implements ICircus{
	
	public Snake(String name, int weight) {
		super(name, weight);
	}

	public void circusShow() {
		System.out.println("Circus Show");
	}

}
