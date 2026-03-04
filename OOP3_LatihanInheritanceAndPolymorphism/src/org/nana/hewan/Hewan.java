package org.nana.hewan;

public abstract class Hewan {
		protected int weight; 
		private int colour;
		private String name;
		
		private Hewan() {
			System.out.println("sebuah objek kucing baru saja di-create dengan default constructor");		
		}
		
		public Hewan(String name, int weight, int colour) {
			this.name = name;
			this.weight = weight;
			this.colour = colour;
		}
		
		public void bersuara() {
			System.out.print("bersuara - ");
		}
		
		public void spesialisasi() {
			System.out.println();
		}

		//Method getter dan setter
		public String getName() {
			return name;
		}
		
		public int getWeight() {
			return weight;
		}
		
		public void setWeight(int weight) {
			this.weight = weight;
		}
		
		public int getColour() {
			return colour;
		}


}
