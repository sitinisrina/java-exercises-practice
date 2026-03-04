public class MainLQueue {
    public static void main(String[] args) {
        Queue<String> q = new QueueBasedOnLinkedList<>();

        // Enqueue
        q.enqueue("A");
        q.enqueue("B");
        q.enqueue("C");
        System.out.println("Isi queue: " + q); // [A, B, C]

        // Lihat front
        System.out.println("Front value: " + q.frontValue()); // A

        // Dequeue
        System.out.println("Dequeue: " + q.dequeue()); // A
        System.out.println("Isi queue setelah dequeue: " + q); // [B, C]

        // Tambahkan lagi
        q.enqueue("D");
        q.enqueue("E");
        System.out.println("Isi queue: " + q); // [B, C, D, E]

        // Panjang
        System.out.println("Length: " + q.length()); // 4

        // Dequeue semua
        while (q.length() > 0) {
            System.out.println("Ambil: " + q.dequeue());
        }
        System.out.println("Queue kosong, length: " + q.length()); // 0
    }
}
