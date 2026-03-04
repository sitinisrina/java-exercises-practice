package com.AplikasiKalkulatorKompleks;

public class Kalkulasi {

//	public static void main(String[] args) {
//		int real_1 = 2;
//		int imaginary_1 = 5;
//		int real_2 = 3;
//		int imaginary_2 = 6;
//		
//		System.out.println("Penjumlahan: " + penjumlahan(real_1, real_2, imaginary_1, imaginary_2));
//		System.out.println("Pengurangan: " + pengurangan(real_1, real_2, imaginary_1, imaginary_2));
//		System.out.println("Perkalian: " + perkalian(real_1, real_2, imaginary_1, imaginary_2));
//		System.out.println("Pembagian: " + pembagian(real_1, real_2, imaginary_1, imaginary_2));
//		System.out.println("Modulus: " + modulus(real_2, imaginary_2));
//		System.out.println("Argument: " + argument(real_2, imaginary_2));
//		System.out.println("Bentuk Polar: " + polar(real_2, imaginary_2));
//		System.out.println("Kuadrat: " + kuadrat(real_1, imaginary_1));
//		System.out.println("Kubik: " + kubik(real_1, imaginary_1));
//		System.out.println("Konjugate: " + konjugat(real_2, imaginary_2));
//	}
		
    public static String toString(int real, int imaginary) {
        if (imaginary > 0)
            return real + " + " + imaginary + "i";
        else if (imaginary < 0)
            return real + " - " + Math.abs(imaginary) + "i";
        else
            return String.valueOf(real);
    }

    public static String toString(double real, double imaginary) {
        if (imaginary >= 0)
            return real + " + " + imaginary + "i";
        else
            return real + " - " + Math.abs(imaginary) + "i";
    }
    
	public static String penjumlahan(int r1, int r2, int im1, int im2) {
		int re = r1 + r2;
		int im = im1 + im2;		
		return toString(re, im);
	}
	
	public static String pengurangan(int r1, int r2, int im1, int im2) {
		int re = r1 - r2;
		int im = im1 - im2;		
		return toString(re, im);
	}
	
	public static String perkalian(int r1, int r2, int im1, int im2) {
		int re = (r1 * r2) - (im1 * im2);
		int im = (r1 * im2) + (r2 * im1);		
		return toString(re, im);
	}
	
	public static String pembagian(int r1, int r2, int im1, int im2) {
		double bagi = Math.pow(r2, 2) + Math.pow(im2, 2);
		double re = (r1 * r2 + im1 * im2) / bagi;
		double im = (im1 * r2 - r1 * im2) / bagi;
		return toString(re, im);
	}
	
	public static double modulus(int r, int im) {
		double akar = Math.pow(r, 2) + Math.pow(im, 2);
		return Math.sqrt(akar);
	}
	
	public static double argument(int r, int im) {
	    if (im == 0) {
	        System.out.println("Division by zero!");
	        return Double.NaN; 
	    }	    
		double arg = (double)r / im;
		return Math.atan(arg);
	}

	public static double polar(int re, int im) {
		double r = modulus(re, im);
		double theta = argument(re, im);
		return r * theta;
	}

	public static String kuadrat(int re, int im) {
		int r = (int) (Math.pow(re, 2) - Math.pow(im, 2));
		int i = re * im + im * re;
		return toString(r,i);
	}
	
	public static String kubik(int re, int im) {
		int r1 = (int) (Math.pow(re, 2) - Math.pow(im, 2));
		int i1 = re * im + im * re;
		int r2 = r1 * re - i1 * im;
		int i2 = r1 * im + i1 * re;
		return toString(r2, i2);
	}
	
	public static String konjugat(int re, int im) {
		if(im >= 0) {
			return re + " - " + Math.abs(im) + "i";
		}
		else {
			return re + " + " + Math.abs(im) + "i";
		}
	}
	
}
