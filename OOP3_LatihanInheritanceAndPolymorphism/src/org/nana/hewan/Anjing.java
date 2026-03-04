package org.nana.hewan;

public class Anjing extends Mamalia implements IBerenang{

	public Anjing(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	@Override
	public void bersuara() {
		System.out.print("Menggonggong - ");
	}
	
	@Override
	public void spesialisasi() {
		System.out.println("Bersahabat dan ceria.");
	}

	@Override
	public void berenang() {
		System.out.println("Berenang gaya anjing");
	}
}
