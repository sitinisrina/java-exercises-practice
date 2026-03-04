package org.nana.hewan;

public class Ayam extends Aves{

	public Ayam(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Berkokok - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Tak bisa terbang.");
	}
}
