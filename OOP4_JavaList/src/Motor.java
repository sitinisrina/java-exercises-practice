
public class Motor extends Bermotor implements ISetang {

	public Motor(String merek, int colour, int roda) {
		super(merek, colour, roda);
	}

	@Override
	public void berbahanBakar() {
		System.out.println("Pertalite");
	}

	@Override
	public void bersetang() {
		System.out.println("Memiliki setang");
	}
}
