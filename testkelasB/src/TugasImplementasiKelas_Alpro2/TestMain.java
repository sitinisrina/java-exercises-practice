package TugasImplementasiKelas_Alpro2;

public class TestMain {
	
    public static void main(String[] args) {
        cTitik titik1 = new cTitik();
        cTitik titik2 = new cTitik(3, 4);
        cTitik titik3 = new cTitik(-3, 4);
        cTitik titik4 = new cTitik(6, 8);
        cTitik titik5 = new cTitik(2,-7);

        cGaris line1 = new cGaris(titik1, titik2);
        cGaris line2 = new cGaris(titik2, titik3);
        cGaris line3 = new cGaris(titik3, titik4);
        cGaris line4 = new cGaris(titik4, titik5);
        cGaris line5 = new cGaris(titik1, titik5);
        cGaris line6 = new cGaris(titik3, titik3);
     
        titik1.infoTitik();
        titik2.infoTitik();
        titik3.infoTitik();
        titik4.infoTitik();
        titik5.infoTitik();
        System.out.println("========================================");

        System.out.println("---TITIK 1 DAN TITIK 2---");
        line1.infoGaris();
        System.out.println(" ");
        System.out.println("---TITIK 2 DAN TITIK 3---");
        line2.infoGaris();
        System.out.println(" ");
        System.out.println("---TITIK 3 DAN TITIK 4---");
        line3.infoGaris();
        System.out.println(" ");
        System.out.println("---TITIK 4 DAN TITIK 5---");
        line4.infoGaris();
        System.out.println(" ");
        System.out.println("---TITIK 5 DAN TITIK 1---");
        line5.infoGaris();
        System.out.println(" ");
        System.out.println("---TITIK 2 DAN TITIK 5---");
        line6.infoGaris();
        System.out.println(" ");
    }
}
