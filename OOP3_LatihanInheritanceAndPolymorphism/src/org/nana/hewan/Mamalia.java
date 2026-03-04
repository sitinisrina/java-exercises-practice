package org.nana.hewan;

public class Mamalia extends Vertebrata{

	public Mamalia(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	public void menyusui() {
		System.out.println("Menyusui anaknya");
	}
}
