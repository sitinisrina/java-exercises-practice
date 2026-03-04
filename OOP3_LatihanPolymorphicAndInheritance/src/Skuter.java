
public class Skuter extends Manual implements ISetang{

	public Skuter(String merek, int colour, int roda) {
		super(merek, colour, roda);
	}
	
	@Override
	public void sistemManual() {
		System.out.println("Dengan kaki");
	}

	@Override
	public void bersetang() {
		System.out.println("Memiliki setang");
	}

}
