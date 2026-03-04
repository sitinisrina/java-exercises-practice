public class Main {
    public static void main(String[] args) {
        // Buat stack kapasitas 5
        Stack<Integer> stack = new StackBasedOnArray<>(5);

        System.out.println("=== UJI STACK BERBASIS ARRAY ===");

        // Push elemen
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Setelah push 10,20,30 : " + stack);

        // Lihat elemen paling atas
        System.out.println("Elemen paling atas (topValue): " + stack.topValue()); // 30

        // Pop elemen
        System.out.println("Pop: " + stack.pop()); // ambil 30
        System.out.println("Isi stack setelah pop: " + stack);

        // Tambah lagi
        stack.push(40);
        stack.push(50);
        System.out.println("Setelah push 40,50 : " + stack);

        // Panjang stack
        System.out.println("Panjang stack (length): " + stack.length());

        // Pop semua elemen
        while (stack.length() > 0) {
            System.out.println("Pop: " + stack.pop());
        }

        System.out.println("Stack kosong, length = " + stack.length());
    }
}
