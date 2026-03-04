
public class Main {

	public static void main(String[] args) {
		Mobil mobilA = new Mobil("Mobilio", 1, 4);
		mobilA.berbahanBakar();
		mobilA.setColour(4);
		System.out.println("Sebuah objek mobil dengan merek " + mobilA.getMerek() + " berwarna " + mobilA.getColour() + " memiliki " + mobilA.getRoda() + " roda.");
	
		Motor motorA = new Motor("Vario", 2, 2);
		motorA.berbahanBakar();
		motorA.setColour(5);
		System.out.println("Sebuah objek motor dengan merek " + motorA.getMerek() + " berwarna " + motorA.getColour() + " memiliki " + motorA.getRoda() + " roda.");
		
		Sepeda sepedaA = new Sepeda("Polygon", 3, 2);
		sepedaA.berbahanBakar();
		sepedaA.setColour(6);
		System.out.println("Sebuah objek sepeda dengan merek " + sepedaA.getMerek() + " berwarna " + sepedaA.getColour() + " memiliki " + sepedaA.getRoda() + " roda.");
		
	}

}
