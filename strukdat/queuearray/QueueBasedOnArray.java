/** Queue ADT (Abstract Data Type) */
interface Queue<E> {

    /** Mengosongkan queue */
    public void clear();

    /** Menambahkan elemen di bagian belakang (rear) */
    public void enqueue(E it);

    /** Menghapus dan mengembalikan elemen di bagian depan (front) */
    public E dequeue();

    /** Melihat nilai elemen di depan (front) tanpa menghapus */
    public E frontValue();

    /** Mengembalikan jumlah elemen yang ada di dalam queue */
    public int length();
}

// Implementasi Queue berbasis Array
class QueueBasedOnArray<E> implements Queue<E> {
    private static final int defaultSize = 10; // ukuran default array

    private int maxSize;   // ukuran maksimum queue
    private int front;     // indeks elemen depan
    private int rear;      // indeks elemen belakang
    private E[] listArray; // array penyimpan elemen

    // Konstruktor default
    QueueBasedOnArray() { this(defaultSize); }

    // Konstruktor dengan ukuran tertentu
    @SuppressWarnings("unchecked")
    QueueBasedOnArray(int size) {
        maxSize = size + 1; // ditambah 1 untuk membedakan kondisi full/empty
        rear = 0;
        front = 1;
        listArray = (E[]) new Object[maxSize]; // buat array generic
    }

    /** Mengosongkan queue */
    public void clear() {
        rear = 0;
        front = 1;
    }

    /** Menambahkan elemen di belakang queue */
    public void enqueue(E it) {
        // Jika penuh → assert gagal
        assert ((rear + 2) % maxSize) != front : "Queue is full";
        rear = (rear + 1) % maxSize;   // increment circular
        listArray[rear] = it;
    }

    /** Menghapus dan mengembalikan elemen di depan queue */
    public E dequeue() {
        // Jika kosong → assert gagal
        assert length() != 0 : "Queue is empty";
        E it = listArray[front];
        front = (front + 1) % maxSize; // increment circular
        return it;
    }

    /** Melihat elemen di depan queue */
    public E frontValue() {
        assert length() != 0 : "Queue is empty";
        return listArray[front];
    }

    /** Mengembalikan jumlah elemen saat ini */
    public int length() {
        return ((rear + maxSize) - front + 1) % maxSize;
    }

    /** Tambahan: untuk menampilkan isi queue (debug) */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        int len = length();
        for (int i = 0; i < len; i++) {
            int idx = (front + i) % maxSize;
            sb.append(listArray[idx]);
            if (i < len - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

