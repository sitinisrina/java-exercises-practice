import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main2 {

	public static void main(String[] args) {
		//Creating a list
		List<Kendaraan> list = new ArrayList<Kendaraan>();
		//adding some elements in the list
		list.add(0, new Mobil("Mobilio", 5, 4));
		list.add(1, new Motor("PCX", 3, 2));
		list.add(2, new Truk("Toyota", 6, 6));
		list.add(3, new Sepeda("Polygon", 5, 3));
		list.add(4, new Skuter("Hexagonal", 4, 2));
		
		List<ISetang> list1 = new ArrayList<ISetang>();
		list1.add(0, new Sepeda("Polygon", 5, 3));
		list1.add(1, new Motor("PCX", 3, 2));
		list1.add(2, new Skuter("Hezagonal", 4, 2));
		
		//iterate list using for each loop
//		for(Kendaraan rides : list) {
//			System.out.println("Sebuah objek " + rides.getClass().getName() + " bermerek " +rides.getMerek() + " bewarna " + rides.getColour() + " dengan " + rides.getRoda() + " roda baru saja dicreate.");
//		}
		for(ISetang ride : list1) {
			System.out.print(ride.getClass().getName()+ " ");
			ride.bersetang();
		}
		
		//iterate list using iterator
//		Iterator<Kendaraan> iterator = list.iterator();
//		while(iterator.hasNext()) {
//			Kendaraan next = iterator.next();
//			System.out.println("Sebuah objek " + next.getClass().getName() + " bermerek " +next.getMerek() + " bewarna " + next.getColour() + " dengan " + next.getRoda() + " roda baru saja dicreate.");
//		}
		
		//iterate list using for loop
//		for(int i = 0; i < list.size(); i++) {
//			Kendaraan element = list.get(i);
//			System.out.println("Sebuah objek " + element.getClass().getName() + " bermerek " + element.getMerek() + " bewarna " + element.getColour() + " dengan " + element.getRoda() + " roda baru saja dicreate.");	
//			System.out.println();
//		}
	}

}
