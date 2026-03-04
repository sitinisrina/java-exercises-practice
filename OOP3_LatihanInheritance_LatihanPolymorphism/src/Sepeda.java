
public class Sepeda extends Kendaraan {
	public Sepeda(String merek, int colour, int roda) {
		super(merek, colour, roda);
	}
	
	@Override
	public void berbahanBakar() {
		System.out.print("none - ");
	}
	
	public void berStang() {
		System.out.print("berstang - ");
	}


}
