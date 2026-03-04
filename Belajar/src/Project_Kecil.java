import java.util.HashMap;
public class Project_Kecil {

	public static void main(String[] args) {
        HashMap<String, String> hmUser = new HashMap<String,String>();
        hmUser.put("semar", "s3m4r");
        hmUser.put("gareng", "g4r3ng");
        hmUser.put("petruk", "p3truk");
        hmUser.put("arjuna", "4rjun4");
        hmUser.put("bagong", "b4g0ng");
        System.out.println(hmUser+" memiliki elemen: "+hmUser.size());  
        hmUser.remove("arjuna");
        System.out.println(hmUser+" memiliki elemen: "+hmUser.size());
        for (String s : hmUser.keySet()) {
            System.out.print(s+"\t");
            System.out.println(hmUser.get(s));
        }
	}
        
}
