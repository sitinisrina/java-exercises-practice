import java.io.*;

// CLASS StackX (stack berbasis array of char)
class StackX {
    private int maxSize;
    private char[] stackArray;
    private int top;

    public StackX(int m) {           // constructor
        maxSize = m;
        stackArray = new char[maxSize];
        top = -1;
    }

    public void push(char c) {       // push ke puncak stack
        stackArray[++top] = c;
    }

    public char pop() {              // pop dari puncak stack
        return stackArray[top--];
    }

    public boolean isEmpty() {       // true jika kosong
        return (top == -1);
    }
}

// CLASS Palindrome (logika cek palindrome dengan stack)
class Palindrome {
    private String input;

    public Palindrome(String s) {
        input = s;
    }

    // Opsional: normalisasi agar tahan spasi/kapital/simbol.
    // Jika ingin "case-sensitive" dan memperhitungkan spasi/simbol,
    // kembalikan saja 's' apa adanya.
    private String clean(String s) {
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                sb.append(Character.toLowerCase(ch));
            }
        }
        return sb.toString();
    }

    public boolean isPalindrome() {
        String s = clean(input);                 // normalisasi
        StackX st = new StackX(s.length());      // siapkan stack

        // push seluruh karakter
        for (int i = 0; i < s.length(); i++) {
            st.push(s.charAt(i));
        }

        // pop untuk membentuk string terbalik
        StringBuilder rev = new StringBuilder();
        while (!st.isEmpty()) {
            rev.append(st.pop());
        }

        // bandingkan
        return s.equals(rev.toString());
    }
}

// CLASS PalindromeApp (MAIN)
class PalindromeApp {
    public static void main(String[] args) throws IOException {
        System.out.println("=== Cek Palindrome dengan Stack ===");
        System.out.println("Tekan Enter tanpa mengetik apa pun untuk keluar.\n");

        while (true) {
            System.out.print("Masukkan string: ");
            String in = readLine();
            if (in == null || in.equals("")) break;

            Palindrome p = new Palindrome(in);
            boolean hasil = p.isPalindrome();

            System.out.println("=> " + (hasil ? "Palindrome" : "Bukan palindrome"));
            System.out.println();
        }
        System.out.println("Selesai.");
    }

    private static String readLine() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        return br.readLine();
    }
}
