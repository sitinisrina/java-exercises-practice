package org.nana.hewan;

public class Semut extends Artoproda implements IMemanjat{

	public Semut(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Sangat kecil - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Memiliki mata majemuk.");
	}

	@Override
	public void memanjatPohon() {
		System.out.println("Memanjat dengan merayap");
	}

}
