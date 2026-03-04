package latihan1;

import java.util.Comparator;

public class SortByName implements Comparator<Animal> {

	public int compare(Animal a, Animal b) {
		return a.getName().compareTo(b.getName());
		// if a < b, return -1 or negative number
		// if a = b, return 0
		// if a > b, return 1 or positive number
		//method compareTo sudah melakukan ketiga hal diatas S
	}
}
