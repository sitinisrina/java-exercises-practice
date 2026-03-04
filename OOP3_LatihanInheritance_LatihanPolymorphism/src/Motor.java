
public class Motor extends Kendaraan{
	public Motor(String merek, int colour, int roda) {
		super(merek, colour, roda);
	}
	
	@Override
	public void berbahanBakar() {
		System.out.print("pertalite - ");
	}
	
	public void berGas() {
		System.out.print("bergas - ");
	}


}
