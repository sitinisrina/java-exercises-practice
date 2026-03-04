public class Main{
    public static void main(String[] args) {
        Queue<Integer> q = new QueueBasedOnArray<>(5); // queue dengan kapasitas 5

        // Enqueue elemen
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Isi queue: " + q); // [10, 20, 30]

        // Lihat front
        System.out.println("Front value: " + q.frontValue()); // 10

        // Dequeue
        System.out.println("Dequeue: " + q.dequeue()); // hapus 10
        System.out.println("Isi queue setelah dequeue: " + q); // [20, 30]

        // Tambah lagi
        q.enqueue(40);
        q.enqueue(50);
        System.out.println("Isi queue: " + q); // [20, 30, 40, 50]

        // Panjang queue
        System.out.println("Length: " + q.length()); // 4

        // Dequeue semua
        while (q.length() > 0) {
            System.out.println("Ambil: " + q.dequeue());
        }

        System.out.println("Queue kosong, length: " + q.length()); // 0
    }
}
