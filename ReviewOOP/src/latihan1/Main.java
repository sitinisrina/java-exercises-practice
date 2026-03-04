package latihan1;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		
		Animal[] makhlukHidup = new Animal[10];
		makhlukHidup[0] = new Human("Nana", 55);
		makhlukHidup[1] = new Human("Zaza", 50);
		makhlukHidup[2] = new Dog("Puddle", 7);
		makhlukHidup[3] = new Dog("Husky", 9);
		makhlukHidup[4] = new Cat("Anggora", 6);
		makhlukHidup[5] = new Cat("Persia", 5);
		makhlukHidup[6] = new Snake("Anaconda", 20);
		makhlukHidup[7] = new Snake("Piton", 15);
		makhlukHidup[8] = new Lizard("Cicak", 2);
		makhlukHidup[9] = new Lizard("Tokek", 3);
		
		// Menciptakan method bersuara dari superclass dan implementasi per objeknya berbeda-beda
		// menggunakan method overriding (polymorphisme dan inheritance)
		for(int i = 0; i < 6; i++) {
			System.out.print("An object makhluk hidup named " + makhlukHidup[i].getName() + " just created");
			makhlukHidup[i].bersuara();
			System.out.println();
		}
		
		// Men-create objek dari ICircus sehingga tidak perlu instanceof 
		ICircus[] makhlukCircus = new ICircus[3];
		makhlukCircus[0] = new Human("Nana", 55);
		makhlukCircus[1] = new Dog("Blackie", 8);
		makhlukCircus[2] = new Snake("Boa", 3);
		for(int i = 0; i < makhlukCircus.length; i++) {
			System.out.println(makhlukCircus[i].getClass().getName() + " just created");
		}
		
		
		List<Animal> list = (List<Animal>) Arrays.asList(makhlukHidup);
		Collections.sort(list);
		//Sorting by name
		Collections.sort(list, new SortByName());
		for(Animal x : list) {
			System.out.println("sebuah objek " + x.getClass().getName() + " bernama " + x.getName() + " dengan berat "+ x.getWeight() + " baru saja dicreate.");
			if(x instanceof ICircus) {
				((ICircus)x).circusShow();
			}
			System.out.println();
		}
		System.out.println("-----------------------------------------------------------------");
		//Sorting by weight
		Collections.sort(list, new SortByWeight());
		for(Animal x : list) {
			System.out.println("sebuah objek " + x.getClass().getName() + " bernama " + x.getName() + " dengan berat "+ x.getWeight() + " baru saja dicreate.");
			if(x instanceof ICircus) {
				((ICircus)x).circusShow();
			}
			System.out.println();
		}		
	}

}
