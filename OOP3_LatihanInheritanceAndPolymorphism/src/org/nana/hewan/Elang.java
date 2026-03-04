package org.nana.hewan;

public class Elang extends Aves{

	public Elang(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Memekik/Menggeram - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Mempunyai sayap dan tubuh yang diselubungi bulu pelepah.");
	}
}
