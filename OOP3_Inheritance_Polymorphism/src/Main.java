
public class Main {
	
	public static void loopHewan(Hewan[] animals) {
		System.out.println("\n\nDi fungsi loop hewan");
		for(Hewan animal : animals) {
			System.out.print("\nnama: " + animal.getName() + " ,");
			animal.bersuara();
		}
	}
	
	public static void main(String[] args) {
		Kucing putih = new Kucing("Putih", 8, 1);
		putih.bersuara();
		putih.berkumis();
		System.out.println("sebuah objek kucing bernama " + putih.getName() + " bewarna " + putih.getColour() + " memiliki berat " + putih.getWeight() + " kg.");
		
		Kucing mocha = new Kucing("Mocha", 5, 2);
		mocha.bersuara();
		mocha.berkumis();
		System.out.println("sebuah objek kucing bernama " + mocha.getName() + " bewarna " + mocha.getColour() + " memiliki berat " + mocha.getWeight() + " kg.");
		
		Anjing blackie =  new Anjing("Blackie", 7, 3);
		blackie.bersuara();
		blackie.menjulurkanLidah();
		System.out.println("sebuah objek anjing bernama " + blackie.getName() + " bewarna " + blackie.getColour() + " memiliki berat " + blackie.getWeight() + " kg.");

		Kucing[] cats = new Kucing[2];
		cats[0] = putih;
		cats[1] = mocha;
		
		for(Kucing cat : cats) {
			System.out.print("\nnama: " + cat.getName() + " ,");
			cat.bersuara();
		}
		System.out.println("\n=====================");
		
		Hewan[] animals = new Hewan[3];
		animals[0] = putih;
		animals[1] = mocha;
		animals[2] = blackie;
		
		
		for(Hewan animal : animals) {
			System.out.print("\nnama: " + animal.getName() + " ,");
			//polymorphism: kita memanggil method 'bersuara' dari kelas Hewan(Super Class) 
			//tapi implementasinya didefinisikan berbeda-beda di sub class
			animal.bersuara();
		}
		
		Hewan[] animals2 = new Hewan[4];
		//Cara dideklarasikan sebagai hewan tapi didefinisikan sebagai kucing
		animals2[0] = new Kucing("Cara", 5, 1);
		//Spike dideklarasikan sebagai hewan tapi didefinisikan sebagai anjing
		animals2[1] = new Anjing("Spike", 9, 2);
		animals2[2] = new Kucing("Kiki", 4, 3);
		animals2[3] = new Anjing("Oggy", 6, 4);
		
		
		
		loopHewan(animals2);

	}
}
