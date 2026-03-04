/** Stack ADT (Abstract Data Type) */
interface Stack<E> {
    /** Mengosongkan stack */
    void clear();

    /** Push elemen ke atas stack */
    void push(E it);

    /** Menghapus dan mengembalikan elemen paling atas */
    E pop();

    /** Mengembalikan elemen paling atas tanpa menghapus */
    E topValue();

    /** Mengembalikan jumlah elemen dalam stack */
    int length();
}

/** Implementasi Stack berbasis Array */
public class StackBasedOnArray<E> implements Stack<E> {
    private static final int defaultSize = 10; // ukuran default stack

    private int maxSize;   // kapasitas maksimum stack
    private int top;       // indeks elemen paling atas
    private E[] listArray; // array penyimpan elemen stack

    // Konstruktor default
    public StackBasedOnArray() { this(defaultSize); }

    // Konstruktor dengan ukuran tertentu
    @SuppressWarnings("unchecked")
    public StackBasedOnArray(int size) {
        maxSize = size;
        top = 0;
        listArray = (E[]) new Object[size]; // buat array generic
    }

    /** Mengosongkan stack */
    @Override
    public void clear() {
        top = 0;
    }

    /** Push: menambahkan elemen ke atas stack */
    @Override
    public void push(E it) {
        assert top != maxSize : "Stack is full";
        listArray[top++] = it; // simpan elemen, lalu increment top
    }

    /** Pop: menghapus & mengembalikan elemen paling atas */
    @Override
    public E pop() {
        assert top != 0 : "Stack is empty";
        return listArray[--top]; // decrement top dulu, lalu ambil elemen
    }

    /** Melihat elemen paling atas tanpa menghapus */
    @Override
    public E topValue() {
        assert top != 0 : "Stack is empty";
        return listArray[top - 1]; // elemen paling atas ada di top-1
    }

    /** Mengembalikan jumlah elemen dalam stack */
    @Override
    public int length() {
        return top;
    }

    /** Untuk debugging: tampilkan isi stack */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < top; i++) {
            sb.append(listArray[i]);
            if (i < top - 1) sb.append(", ");
        }
        sb.append("] (top=").append(top).append(")");
        return sb.toString();
    }
}
