package org.nana.hewan;

public class Kucing extends Mamalia implements IMemanjat {

	public Kucing(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Mengeong - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Memiliki kumis.");
	}

	@Override
	public void memanjatPohon() {
		System.out.println("Memanjat dengan menggunakan cakar");
	}
	
}
