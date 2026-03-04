package org.nana.program;

import org.nana.hewan.Hewan;

public class Monyet extends Hewan {

	public Monyet(String name, int weight, int colour) {
		super(name, weight, colour);
	}
	
	@Override
	public int getWeight() {
		return weight / 10;
	}

}
