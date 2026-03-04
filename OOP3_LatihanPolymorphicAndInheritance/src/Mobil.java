
public class Mobil extends Bermotor {

	public Mobil(String merek, int colour, int roda) {
		super(merek, colour, roda);
	}
	
	@Override
	public void berbahanBakar(){
		System.out.println("Pertamax");
	}
}
