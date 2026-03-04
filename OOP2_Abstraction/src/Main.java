
public class Main {

	public static void main(String[] args) {
		//we create/instantiate object of class Kucing
		Kucing putih = new Kucing("Putih", 8, 1);
		putih.bersuara();
		putih.setWeight(9);

		System.out.println("objek kucing bernama " + putih.getName() + " dengan berat " + putih.getWeight() + " berwarna " + putih.getColour());
		
		Kucing mocha = new Kucing("Mocha", 5, 2);
		mocha.bersuara();
		
		System.out.println("objek kucing bernama " + mocha.getName() + " dengan berat " + mocha.getWeight() + " berwarna " + mocha.getColour());
		
		Anjing blackie = new Anjing(9, 3, "Blackie");
		blackie.bersuara();
		
		System.out.println("objek anjing bernama " + blackie.getName() + " dengan berat " + blackie.getWeight() + " berwarna " + blackie.getColour());

//		Anjing snowy = new Anjing(); gabisa dipanggill karena di-hide
	}

}
