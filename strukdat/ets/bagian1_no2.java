import java.io.*;

// CLASS StackX
class StackX {
    private int maxSize;
    private char[] stackArray;
    private int top;

    public StackX(int m) { // constructor
        maxSize = m;
        stackArray = new char[maxSize];
        top = -1;
    }

    public void push(char j) { // menaruh sebuah item untuk diletakkan pada top of stack
        stackArray[++top] = j;
    }

    public char pop() { // ambil sebuah item dari top of stack
        return stackArray[top--];
    }

    public char peek() { // lihat item di top of stack
        return stackArray[top];
    }

    public boolean isEmpty() { // true jika stack dalam keadaan kosong
        return (top == -1);
    }
} // end class StackX


// CLASS Reverser
class Reverser {
    private String input;  // input string
    private String output; // output string

    public Reverser(String in) { // constructor
        input = in;
    }

    public String doRev() { // membalikkan string
        int stackSize = input.length(); // menentukan stack size
        StackX theStack = new StackX(stackSize); // membuat stack

        for (int j = 0; j < input.length(); j++) {
            char ch = input.charAt(j); // ambil karakter dari input
            theStack.push(ch); // masukkan ke stack
        }

        output = "";
        while (!theStack.isEmpty()) {
            char ch = theStack.pop(); // ambil karakter dari stack
            output = output + ch; // tambahkan ke output
        }
        return output;
    }
} // end class Reverser


// CLASS ReverseApp (MAIN)
class ReverseApp {
    public static void main(String[] args) throws IOException {
        String input, output;

        while (true) {
            System.out.print("Enter a string: ");
            System.out.flush();
            input = getString(); // membaca string dari keyboard

            if (input.equals("")) break; // keluar jika kosong

            Reverser theReverser = new Reverser(input);
            output = theReverser.doRev();
            System.out.println("Reversed: " + output);
        }
    }

    // method bantu untuk membaca input dari keyboard
    public static String getString() throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        String s = br.readLine();
        return s;
    }
} // end class ReverseApp
