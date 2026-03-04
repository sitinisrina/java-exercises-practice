package PraktikumAlpro2;

public class PraktikumAlpro2_2_LinearSeacrh {

	public static void main(String[] args) {
		int[] data = {5, 29, 12, 15, 37, 23, 27, 30, 22, 54, 14, 78, 70};
		int key = 70;
		int indeks = searchingLinearfromBehind(data, key);
		
		if(indeks != 0) {
			System.out.println("Nomor " + key + " berada pada urutan ke " + indeks);
		}
		else {
			System.out.println("Nomor " + key + " tidak ditemukan");
		}
		
	}
	
	public static int searchingLinearfrominFront(int[] data, int key) {
		int k = 0;
		int n = data.length;
		boolean ketemu = false;
		while(k < n && ketemu == false) {
			if(key == data[k]) {
				ketemu = true;
			}
			else {
				k += 1;
			}
		}
		if(ketemu)
			return k + 1;
		else
			return 0;
	}

	public static int searchingLinearfromBehind(int[] data, int key) {
		int k = data.length -1;
		int n = 0;
		boolean ketemu = false;
		while(k > n && ketemu == false) {
			if(key == data[k]) {
				ketemu = true;
			}
			else {
				k -= 1;
			}
		}
		if(ketemu)
			return k + 1;
		else
			return 0;
	}

}
