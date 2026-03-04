
public class Mobil extends Kendaraan{
	public Mobil(String merek, int colour, int roda) {
		super(merek, colour, roda);
	}
	
	@Override
	public void berbahanBakar() {
		System.out.print("pertamina - ");
	}
	
	public void berKemudi() {
		System.out.print("berkemudi - ");
	}

}
