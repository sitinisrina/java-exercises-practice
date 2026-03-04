package PraktikumAlpro_ClassObject;

public class Main {
	public static void main(String[] args) {
		Kendaraan[] rides = new Kendaraan[4];
		rides[0] = new Mobil("Mobil-Mobilio", 4, "B 1478 AG");
		rides[1] = new Motor("Motor-Vario", 2, "A 1234 BT");
		rides[2] = new Truk("Truk-Honda", 4, "L 1352 E");
		rides[3] = new Sepeda("Sepeda-Polygon", 2, "None");
		
		for(int x = 0; x < rides.length; x++) {
			System.out.println("======================================");
			System.out.println("Jenis Kendaraan: " + rides[x].getMerek());
			System.out.println("Jumlah roda: " + rides[x].getRoda());
			System.out.print("Jenis Bahan Bakar: ");
			rides[x].berbahanBakar();
			System.out.println("Nomor Plat: " + rides[x].getPlat());
			System.out.println("======================================");
		}
	}

}
