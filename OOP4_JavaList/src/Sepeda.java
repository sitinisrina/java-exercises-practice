
public class Sepeda extends Manual implements ISetang {

	public Sepeda(String merek, int colour, int roda) {
		super(merek, colour, roda);
	}

	@Override
	public void sistemManual() {
		System.out.println("Mengayuh");
	}

	@Override
	public void bersetang() {
		System.out.println("Memiliki setang");
	}
}
