package latihan1;

import java.util.Comparator;

public class SortByWeight implements Comparator<Animal> {

	public int compare(Animal a, Animal b) {
		return a.getWeight() - b.getWeight();
		// if a < b, return -1 or negative number
		// if a = b, return 0
		// if a > b, return 1 or positive number
		
	}
}
