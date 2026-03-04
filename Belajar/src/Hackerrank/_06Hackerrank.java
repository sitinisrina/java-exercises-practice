package Hackerrank;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

public class _06Hackerrank {
	public static String findDay(int month, int day, int year) {
		return  DayOfWeek.from(LocalDate.of(year, month, day)).name();
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the date: ");
		int date = sc.nextInt();
		System.out.println(findDay(date, date, date));
		sc.close();
	}

}
