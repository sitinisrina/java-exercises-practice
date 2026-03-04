
public class Anjing extends Hewan{

	public Anjing(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("menggonggong - ");
	}

	public void menjulurkanLidah() {
		System.out.print("menjulurkan lidah - ");
	}

}
