// 1) Interface ADT Stack
interface StackADT<E> {
    void push(E item);
    E pop();
    E peek();
    boolean isEmpty();
    int size();
}

// 2) Implementasi Stack menggunakan array
class ArrayStack<E> implements StackADT<E> {
    private E[] data;
    private int top;

    @SuppressWarnings("unchecked")
    public ArrayStack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be > 0");
        data = (E[]) new Object[capacity];
        top = -1;
    }

    @Override
    public void push(E item) {
        if (top == data.length - 1) {
            throw new RuntimeException("Stack penuh!");
        }
        data[++top] = item;
    }

    @Override
    public E pop() {
        if (isEmpty()) throw new RuntimeException("Stack kosong!");
        return data[top--];
    }

    @Override
    public E peek() {
        if (isEmpty()) throw new RuntimeException("Stack kosong!");
        return data[top];
    }

    @Override
    public boolean isEmpty() { return top == -1; }

    @Override
    public int size() { return top + 1; }
}

// 3) Palindrome checker menggunakan Stack
public class PalindromeChecker {
    // Normalisasi: hanya huruf/angka, lowercase
    private static String normalize(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }
        return sb.toString();
    }

    // Cek palindrome memakai Stack: O(n) waktu, O(n) ruang
    public static boolean isPalindromeUsingStack(String input) {
        String norm = normalize(input);
        if (norm.length() <= 1) return true; // kosong/1 huruf otomatis palindrome

        ArrayStack<Character> stack = new ArrayStack<>(norm.length());

        // Push semua karakter
        for (int i = 0; i < norm.length(); i++) {
            stack.push(norm.charAt(i));
        }

        // Bentuk string terbalik dengan pop
        StringBuilder reversed = new StringBuilder(norm.length());
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        // Bandingkan
        return norm.contentEquals(reversed);
    }

    // ---- Main: contoh pemakaian ----
    public static void main(String[] args) {
        String[] tests = {
            "level",
            "madam",
            "Kasur ini rusak",
            "A man, a plan, a canal: Panama!",
            "DATA STRUKTUR",
            "No lemon, no melon",
            "12321",
            "Not a palindrome"
        };

        for (String t : tests) {
            boolean ok = isPalindromeUsingStack(t);
            System.out.printf("\"%s\" -> %s%n", t, ok ? "PALINDROME" : "bukan palindrome");
        }
    }
}
