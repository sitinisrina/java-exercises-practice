package org.nana.hewan;

public class Reptile extends Vertebrata{

	public Reptile(String name, int weight, int colour) {
		super(name, weight, colour);
	}

	public void melata() {
		System.out.println("Makhluk hidup melata");
	}
}
