package org.nana.hewan;

public class Siput extends Molusca {

	public Siput(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Sangat kecil - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Memiliki satu atau lebih pasang tentakel yang muncul dari kepala.");
	}
}
