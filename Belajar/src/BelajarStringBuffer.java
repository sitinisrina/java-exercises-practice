public class BelajarStringBuffer {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Hello ");
		//append method
		int x = 10;
		for (int i = 1; i < x; i++) {
			sb.append(i);	
			if (i < x - 1) {
				sb.append(", ");				
			}
		}
		System.out.println(sb);
		
		//insert method
		sb.insert(2, "Java");
		System.out.println(sb);
		
		//replace method
		sb.replace(1, 3, "Java");
		System.out.println(sb);
		
		//delete method
		sb.delete(2, 4);
		System.out.println(sb);
		
		//reverse method
		sb.reverse();
		System.out.println(sb);
	}
	//String itu immutable (tidak bisa berubah), kalau string buffer mutable (bisa berubah)

}
