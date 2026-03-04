package Hackerrank;
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class JavaList {
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int index = input.nextInt();
		List<Integer> list = new ArrayList<Integer>();
		for(int i = 0; i < index; i++) {
			int inside = input.nextInt();
			list.add(i, inside);
		}
		int howmanydoyouwanttoinsert = input.nextInt();
		System.out.println("Insert");
		int indeks = input.nextInt();
		int insertNumber = input.nextInt();
		list.add(indeks, insertNumber);
		System.out.println("Delete");
		int deleteIndex = input.nextInt();
		list.remove(deleteIndex);
		for(int i=0; i< list.size();i++){
			System.out.print(list.get(i)+" ");  
		}
		
		
	}
}
