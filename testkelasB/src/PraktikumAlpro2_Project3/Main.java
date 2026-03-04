package PraktikumAlpro2_Project3;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {	
	
    public static void main(String[] args) throws FileNotFoundException {
    	//Membaca File CSV
        String csvFile = ("C:/Users/Lenovo/Downloads/Tugas3AlproCSV.csv"); 
        String line = "";
        String csvSplitBy = ","; 
        
    	BufferedReader br = new BufferedReader(new FileReader(csvFile));
    	int jumlahMahasiswa = 152; //dari CSV file
        DataMahasiswa[] absensi = new DataMahasiswa[jumlahMahasiswa];
        
    	Scanner inputNRP = new Scanner(System.in);
    	long resultNRP = inputNRP.nextLong();

        try {
            int counter = 0;
            //isi array absensi dengan data anak yaitu nrp dan nama
            while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);
                absensi[counter++] = new DataMahasiswa(Long.parseLong(data[0]), data[1]);
            }
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
        finally {
        	try {
				br.close();
				inputNRP.close();
			} 
        	catch (IOException e) {
				e.printStackTrace();
			}
        }
        //Data diurutkan
		ascendingSelectionSort(absensi);
		
		//Pencarian data menggunakan method binary search dengan entering nrp
		DataMahasiswa indeks = searchingBinary(absensi, resultNRP);
		
		if(indeks != null) {
			System.out.println("Mahasiswa dengan NRP " + resultNRP + " adalah " + indeks.getName());
		}
		else {
			System.out.println("Mahasiswa dengan NRP " + resultNRP + " tidak ditemukan");
		}

		System.out.println();
		
		//Menampilkan data setelah diurutkan 
		for (int j = 0; j < absensi.length; j++) {
        	System.out.print(absensi[j].getNRP() + " ");
        	System.out.println(absensi[j].getName());	
			
		}

    }
    
	public static void ascendingSelectionSort(DataMahasiswa[] absen) {
		int count = absen.length;
		for (int i = 0; i < count-1; i++) {
			int temporary = i;
			for (int j = (i + 1); j < count; j++ ) 
				if (absen[j].getNRP() < absen[temporary].getNRP()) 
					temporary = j;
			DataMahasiswa change = absen[temporary];
			absen[temporary] = absen[i];
			absen[i] = change;
		}
	}

	public static DataMahasiswa searchingBinary(DataMahasiswa[] data, long nrp) {
		int left = 0;
		int right = data.length - 1;
		while(right >= left) {
			int middle = (left + right) / 2;
			long midNRP = data[middle].getNRP();
			if(nrp == midNRP) {
				return data[middle];
			}
			else if(nrp < midNRP){
				right = middle -1;
			}
			else {
				left = middle + 1;
			}
		}
		return null;
	}

}
