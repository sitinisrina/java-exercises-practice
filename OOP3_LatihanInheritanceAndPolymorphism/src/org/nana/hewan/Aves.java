package org.nana.hewan;

public class Aves extends Vertebrata {

	public Aves(String name, int weight, int colour) {
		super(name, weight, colour);
	}
	
	public void bertelur() {
		System.out.println("Makhluk hidup jenis unggas");
	}

	@Override
	public int  getWeight() {
		return weight / 2;
	}
}
