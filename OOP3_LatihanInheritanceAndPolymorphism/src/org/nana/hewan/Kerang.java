package org.nana.hewan;

public class Kerang extends Molusca{

	public Kerang(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Sangat kecil - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Tidak memiliki kepala dan otak.");
	}

}
