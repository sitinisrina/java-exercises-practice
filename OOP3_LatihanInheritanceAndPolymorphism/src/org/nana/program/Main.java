package org.nana.program;

import org.nana.hewan.Anjing;
import org.nana.hewan.Ayam;
import org.nana.hewan.Biawak;
import org.nana.hewan.Elang;
import org.nana.hewan.Hewan;
import org.nana.hewan.IBerenang;
import org.nana.hewan.IMemanjat;
import org.nana.hewan.Kerang;
import org.nana.hewan.Kucing;
import org.nana.hewan.Semut;
import org.nana.hewan.Siput;
import org.nana.hewan.Udang;
import org.nana.hewan.Ular;

public class Main {

	public static void main(String[] args) {
		Hewan[] animals = new Hewan[10];
		animals[0] = new Kucing("Putih", 9, 10);
		animals[1] = new Anjing("Buldog", 12, 9);
		animals[2] = new Ayam("Goyeng", 5, 8);
		animals[3] = new Elang("Elang", 7, 7);
		animals[4] = new Biawak("Kodomo", 20, 6);
		animals[5] = new Ular("Anaconda", 30, 5);
		animals[6] = new Siput("Snail", 1, 4);
		animals[7] = new Kerang("Kerang", 1, 3);
		animals[8] = new Semut("Ant", 1, 2);
		animals[9] = new Udang("Udang", 1, 1);
		
		for(Hewan x : animals) {
			System.out.print("Sebuah objek "+ x.getClass().getName() + " bernama " + x.getName() + " bewarna " + x.getColour() + " dengan berat " + x.getWeight() + " kg baru saja dicreate. ");
			x.bersuara();
			x.spesialisasi();
			//mendemonstrasikan pengecekan tipe pada saat runtime dan typecasting menggunaknan class
//			if (x instanceof Kucing) {
//				((Kucing)x).memanjatPohon();
//			}
//			else if (x instanceof Biawak) {
//				((Biawak)x).memanjatPohon();
//			}
//			else if (x instanceof Ular) {
//				((Ular)x).memanjatPohon();
//			}
//			else if(x instanceof Semut) {
//				((Semut)x).memanjatPohon();
//			}
			
			//Demonstrasi pengecekan tipe dengan menggunakan interface
			if (x instanceof IMemanjat) {
				((IMemanjat)x).memanjatPohon();
			}
			if (x instanceof IBerenang) {
				((IBerenang)x).berenang();
			}

			System.out.println();
		}
		
		System.out.println("------------------------------");
		
		IMemanjat[] tukangPanjat = new IMemanjat[5];
		tukangPanjat[0] = new Kucing("Putih", 10, 1);
		tukangPanjat[1] = new Kucing("Mocha", 5, 2);
		tukangPanjat[2] = new Biawak("Kodomo", 12, 3);
		tukangPanjat[3] = new Ular("Snake", 5, 4);
		tukangPanjat[4] = new Semut("Ants", 1, 5);
//		tukangPanjat[5] = new Udang("Udang", 1, 6);
		
		for(IMemanjat x : tukangPanjat) {
			System.out.print(x.getClass().getName() + " ");
			x.memanjatPohon();
		}
	}

}
