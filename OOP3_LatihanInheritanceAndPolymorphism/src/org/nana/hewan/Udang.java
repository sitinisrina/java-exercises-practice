package org.nana.hewan;

public class Udang extends Artoproda implements IBerenang {

	public Udang(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Sangat kecil - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Bewarna gelap dan punggung bermotif.");
	}

	@Override
	public void berenang() {
		System.out.println("Berenang gaya udang");
	}

}
