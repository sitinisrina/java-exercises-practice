
public class Kucing extends Hewan {

	public Kucing(String name, int weight, int colour) {
		super(name, weight, colour); //memanggil constructor dari superclass Hewan
	}
	
	@Override
	public void bersuara() { //polymorphism
		System.out.print("mengeong - ");
	}

	public void berkumis() { //new methods introduced in Kucing
		System.out.print("berkumis - ");
	}

	
}
