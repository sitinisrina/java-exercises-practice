package org.nana.hewan;

public class Ular extends Reptile implements IMemanjat {

	public Ular(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Menjulurkan lidah - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Bersisik.");
	}

	@Override
	public void memanjatPohon() {
		System.out.println("Memanjat dengan melingkar");
	}
	
}
