
public class BelajarString {

	public static void main(String[] args) {
		//creating string by java string literal
		String s1 = "Java";
		char[] ch = {'s','t','r','i','n','g'};
		//converting char array to string
		String s2 = new String(ch);
		//creating java string by new keyword
		String s3 = new String("Java");
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(ch);
		System.out.println();
		
		//test immutable string
		String s= "Sachin";
		String s4 = s.concat("Tendulkar"); 
		System.out.println(s4);
		System.out.println();
		
		//java string compare using equals() method
		System.out.println(s1.equals(s2)); //Harus sama persis
		System.out.println(s1.equalsIgnoreCase(s3)); //mengabaikan huruf besar kecilnya
		//java string compare using operator 
		System.out.println(s1 == s2);
		System.out.println(s1 == s3); // dia mengacu ke sebuah objek yang sama, karena s3 berasal dari new dia menjadi 2 objek yang berbeda sehingga false
		//java string using compareTo() method
		System.out.println(s1.compareTo(s2));
		System.out.println(s1.compareTo(s3));
		System.out.println(s1.compareTo(s));
		//compareTo() ketika angkanya sama maka dia menghasilkan 0, ketika angka di depan lebih besar maka dia menghasilkan positif, dan sebaliknya negatif
		System.out.println();
		
		//string concatenation in java
		String st = "Sachin" + " Tendulkar";
		System.out.println(st);
		String str = 50 + 30 + "String" + 40 + 40; // tanda + bisa 2 arti, penjumlahan biasa atau penggabungan(concat)
		System.out.println(str);
		StringBuilder st1 = new StringBuilder("Hello");
		StringBuilder st2 = new StringBuilder(" World");
		StringBuilder st3 = st1.append(st2);
		System.out.println(st3);
		String st4 = String.format("%s%s %d %f",st1, st2, 80, Math.PI);
		System.out.println(st4.toString());
		
		//java substring
		//System.out.println(s,substring(0,2));
		
		//java string class method
		System.out.println(s.toUpperCase());//SACHIN    
		System.out.println(s.toLowerCase());//sachin    
		System.out.println(s);//Sachin(no change in original) 
		
		
	}

}
