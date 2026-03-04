package org.nana.hewan;

public class Biawak extends Reptile implements IMemanjat, IBerenang {

	public Biawak(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Menjulurkan lidah - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Memiliki ekor yang panjang.");
	}

	@Override
	public void memanjatPohon() {
		System.out.println("Memanjat dengan merayap pakai kuku");
	}

	@Override
	public void berenang() {
		System.out.println("Berenang gaya biawak");
	}
	
}
