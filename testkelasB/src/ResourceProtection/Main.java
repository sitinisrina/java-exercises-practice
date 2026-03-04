package ResourceProtection;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String csvFile = ("C:/Users/Lenovo/Downloads/Tugas3AlproCSV.csv"); // Ganti dengan path sesuai lokasi file CSV Anda
        String line = "";
        String csvSplitBy = ","; // Separator pada file CSV (misalnya, koma)
        BufferedReader br = null;
        
//      try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
        try {
        	br = new BufferedReader(new FileReader(csvFile));
            while ((line = br.readLine()) != null) {
                // Gunakan split untuk memisahkan baris menjadi array berdasarkan koma
                String[] data = line.split(csvSplitBy);
                
                // Lakukan sesuatu dengan data yang telah Anda baca, misalnya:
                for (String item : data) {
                    System.out.print(item + " ");
                }
                System.out.println(); // Print baris baru setiap selesai membaca baris
            }
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
    }

}
