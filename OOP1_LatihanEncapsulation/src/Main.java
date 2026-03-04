
public class Main {
	public static void main(String[] args) {
		Mobil mobil1 = new Mobil("Mobilio");
		mobil1.colour = 1;
		mobil1.roda = 4;
		mobil1.berbahanBakar();
		
		mobil1.merek = "kijang";
		
		System.out.println("objek mobil bermerek " + mobil1.merek + " dengan warna " + mobil1.colour + " dan beroda " + mobil1.roda);
		
//		Motor beat = new Motor("Beat");
//		beat.colour = 2;
//		beat.roda = 2;
//		beat.berbahanBakar();
//		
//		System.out.println("objek motor bermerek " + beat.merek + " dengan warna " + beat.colour + " dan beroda " + beat.roda);
//	
//		Sepeda polygon =  new Sepeda("Polygon");
//		polygon.colour = 3;
//		polygon.roda = 2;
//		polygon.berbahanBakar();
//		
//		System.out.println("objek sepeda bermerek " + polygon.merek + " dengan warna " + polygon.colour + " dan beroda " + polygon.roda);
	}
	
}
