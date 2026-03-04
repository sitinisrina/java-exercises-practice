
public class Main {

	public static void main(String[] args) {
		Kendaraan[] rides = new Kendaraan[5];
		rides[0] = new Mobil("Mobilio", 1, 4);
		rides[1] = new Motor("PCX", 2, 2);
		rides[2] = new Truk("Toyota", 3, 6);
		rides[3] = new Sepeda("Polygon", 4, 3);
		rides[4] = new Skuter("Hexagonal", 5, 2);
		
		for(Kendaraan x : rides) {
			System.out.println("Sebuah objek bermerek " + x.getClass().getName() + " bewarna " + x.getColour() + " dengan " + x.getRoda() + " roda baru saja dicreate.");
			if (x instanceof Bermotor) {
				((Bermotor) x).berbahanBakar();
			}
			if(x instanceof Manual) {
				((Manual) x).sistemManual();
			}
			if (x instanceof ISetang) {
				((ISetang)x).bersetang();
			}
			System.out.println();
		}
		
	}

}
