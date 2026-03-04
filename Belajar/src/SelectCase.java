import java.util.Scanner;

public class SelectCase {

	public static void main(String[] args) {
		Scanner project = new Scanner(System.in);
		
		System.out.print("Enter number: ");
		int x = project.nextInt();
		project.close();
		switch(x) {
		case 1:
			System.out.println("satu");
			break;
		case 2:
			System.out.println("dua");
			break;
		case 3:
			System.out.println("tiga");
			break;
		default:
			System.out.println("-");
		}
				
	}

}
