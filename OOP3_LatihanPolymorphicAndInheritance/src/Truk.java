
public class Truk extends Bermotor{

	public Truk(String merek, int colour, int roda) {
		super(merek, colour, roda);
	}
	
	@Override
	public void berbahanBakar() {
		System.out.println("Mesin Diesel");
	}

}
