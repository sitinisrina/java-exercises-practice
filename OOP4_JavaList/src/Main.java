import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		Kendaraan[] rides = new Kendaraan[5];
		rides[0] = new Mobil("Mobilio", 1, 4);
		rides[1] = new Motor("PCX", 2, 2);
		rides[2] = new Truk("Toyota", 3, 6);
		rides[3] = new Sepeda("Polygon", 4, 3);
		rides[4] = new Skuter("Hexagonal", 5, 2);
		
		//convert array(rides) to java list(list)
		List<Kendaraan> list = (List<Kendaraan>) Arrays.asList(rides);
		
		
		for(Kendaraan x : list) {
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
