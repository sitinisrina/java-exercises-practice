package PraktikumAlpro_Inheritance;

public class Main {

	public static void main(String[] args) {
		Restoran[] resto = new Restoran[4];
		resto[0] = new BasedOnTime("Kakkoi", "Barbeque");
		resto[1] = new BasedOnOrder("Shabu Hachi", "HotPot");
		resto[2] = new FastFood("McDonald", "Ayam");
		resto[3] = new OrdinaryFood("Solaria", "Home Made");
		
		for(int i = 0; i < resto.length; i++) {
			System.out.println("================================");
			System.out.println("Nama Restoran: " + resto[i].getNama_Resto());
			System.out.println("Jenis Makanan: " + resto[i].getJenis_Makanan());			
			resto[i].Pelayanan();
			if (resto[i] instanceof BasedOnTime || resto[i] instanceof BasedOnOrder) {
                resto[i].Porsi();
            } else {
                resto[i].WaktuPenyajian();
            }
			System.out.println("================================");
		}
		

	}

}
