package testkelasB;
public class soal_n03 {
    public static void main(String[] args) {
        int val = 2;
        Test t = new Test(val);
    }
}

class Test {
    int x;
    Test(String s) {
    	this();
        System.out.println(s);
        System.out.println("This");
    }
    Test(int x) {
        this("is");
    }
    Test() {
        System.out.println("a test.");
    }
}
