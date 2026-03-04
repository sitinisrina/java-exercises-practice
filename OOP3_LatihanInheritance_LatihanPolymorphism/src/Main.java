
public class Main {

	public static void main(String[] args) {
		Kendaraan[] ride = new Kendaraan[3];
		ride[0] = new Mobil("CRV", 1, 4);
		ride[1] = new Motor("PCX", 2, 2);
		ride[2] = new Sepeda("Polygon", 3, 2);
		
		for(Kendaraan x : ride) {
			x.berbahanBakar();
			System.out.println("sebuah objek "+ x.getClass().getName() + " dengan  merek " + x.getMerek() + " bewarna " + x.getColour() + " dengan roda " + x.getRoda() + " baru saja dicreate.");
		}

	}

}
