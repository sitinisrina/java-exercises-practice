package com.mycompany.aplikasikonversitemperatur;
import java.util.HashMap;

public class HashMapUser {
	HashMap<String, String> dataUser = new HashMap();
	
	HashMapUser(){
		dataUser.put("semar","s3m4r");
		dataUser.put("gareng", "g4r3ng");
		dataUser.put("petruk", "p3truk");
		dataUser.put("bagong","b4g0ng");
	}
	
	protected HashMap getUser(){
		return dataUser;
	}
	
	public void tambahUser(String nama, String pwd){
		dataUser.put(nama,pwd);
	}
	
	public void hapusUser(String nama) {
		dataUser.remove(nama);
	}
}
