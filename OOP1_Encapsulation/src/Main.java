
public class Main {

	public static void main(String[] args) {
		System.out.println("Nama class = " + Kucing.className);
		//we create/instantiate object of class Kucing
		Kucing putih = new Kucing("Putih");
		putih.bersuara();
		putih.colour = 1;
		//putih.nama = "Putih";
		putih.weight = 8;
		
		System.out.println("objek kucing bernama " + putih.nama + " dengan berat " + putih.weight + " berwarna " + putih.colour);
		
		Kucing mocha = new Kucing("Mocha");
		mocha.bersuara();
		mocha.colour = 2;
		//mocha.nama = "Coklat";
		mocha.weight = 5;
		
		System.out.println("objek kucing bernama " + mocha.nama + " dengan berat " + mocha.weight + " berwarna " + mocha.colour);
		
		Anjing blackie = new Anjing();
		blackie.bersuara();
		blackie.colour = 3;
		blackie.nama = "Blackie";
		blackie.weight = 9;
		
		System.out.println("objek anjing bernama " + blackie.nama + " dengan berat " + blackie.weight + " berwarna " + blackie.colour);

		
	}

}
