public class Main {
    public static void main(String[] args) {
        Stack<Integer> st = new StackBasedOnLinkedList<>();

        System.out.println("=== UJI LINKED STACK ===");

        // Push beberapa elemen
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println("Setelah push 10,20,30 : " + st);

        // Lihat top
        System.out.println("Top value: " + st.topValue());

        // Pop elemen
        System.out.println("Pop: " + st.pop());
        System.out.println("Isi stack setelah pop: " + st);

        // Push lagi
        st.push(40);
        st.push(50);
        System.out.println("Setelah push 40,50 : " + st);

        // Panjang stack
        System.out.println("Length: " + st.length());

        // Pop semua elemen
        while (st.length() > 0) {
            System.out.println("Pop: " + st.pop());
        }

        System.out.println("Stack kosong, length = " + st.length());
    }
}
