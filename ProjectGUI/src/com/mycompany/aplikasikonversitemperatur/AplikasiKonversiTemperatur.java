package com.mycompany.aplikasikonversitemperatur;

public class AplikasiKonversiTemperatur {
    public static void main(String[] args) {
        HashMapUser user = new HashMapUser();
//        System.out.println("Hello World!"+user.getUser().keySet());
//        user.tambahUser("bandung", "abc12");
//        System.out.println("Hello World!"+user.getUser().keySet());
          HalLogin login = new HalLogin(user.getUser());

    }
}
