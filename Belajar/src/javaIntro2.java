

import java.util.Scanner;

public class javaIntro2 {
	public static void main(String args[]) {
		Scanner secondProject = new Scanner (System.in);
		
		System.out.print("enter a: ");
		double a = secondProject.nextDouble();
		System.out.print("enter b: ");
		double b = secondProject.nextDouble();
		System.out.print("enter c: ");
		double c = secondProject.nextDouble();
		secondProject.close();
		
		double x1, x2;
		double disk = (b*b) - (4*a*c);
		if (disk == 0) {
			x1 = -b / (2*a);x2 = x1;
			System.out.println("Akar kembar = " + x1);
		}
		else if (disk > 0) {
			x1 = (-b + Math.sqrt(disk)) / (2*a);
			x2 = (-b - Math.sqrt(disk)) / (2*a);
			System.out.println("Akar real berbeda");
		}
		else {
			System.out.println("Akar kompleks");
		}
	}

}
