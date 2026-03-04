
import java.util.Scanner;;

public class javaIntro {
	
	
	
	public static void main (String args[]) {
		Scanner firstProject = new Scanner(System.in);
		System.out.print("Enter r: ");
		//int r = 5;
		double r = firstProject.nextDouble();
		firstProject.close();
		double lingkaran = r * r * Math.PI;
		System.out.println(lingkaran);
	}
}
