public class BinarySearchLogic {

    // Versi sederhana, tanpa log, pakai konvensi kamu:
    // return: posisi (1-based), 0 jika tidak ditemukan
    public static int searchingBinary(int[] data, int key) {
        int bawah = 0;
        int atas = data.length - 1;

        while (atas >= bawah) {
            int tengah = (bawah + atas) / 2;
            if (key == data[tengah]) {
                return tengah + 1; // urutan ke-
            } else if (key < data[tengah]) {
                atas = tengah - 1;
            } else {
                bawah = tengah + 1;
            }
        }
        return 0;
    }

    // Versi dengan log, buat dipakai GUI
    public static int searchingBinaryWithLog(int[] data, int key, StringBuilder log) {
        int bawah = 0;
        int atas = data.length - 1;
        int langkah = 1;

        while (atas >= bawah) {
            int tengah = (bawah + atas) / 2;

            log.append("Langkah ").append(langkah).append(":\n");
            log.append("  bawah = ").append(bawah)
               .append(", atas = ").append(atas).append("\n");
            log.append("  tengah = ").append(tengah)
               .append(", data[tengah] = ").append(data[tengah]).append("\n");

            if (key == data[tengah]) {
                log.append("  >> Key cocok!\n\n");
                return tengah + 1; // posisi 1-based, konsisten dengan versi atas
            } else if (key < data[tengah]) {
                log.append("  >> Key lebih kecil, geser 'atas'\n\n");
                atas = tengah - 1;
            } else {
                log.append("  >> Key lebih besar, geser 'bawah'\n\n");
                bawah = tengah + 1;
            }

            langkah++;
        }

        log.append("Key ").append(key)
           .append(" tidak ditemukan setelah ")
           .append(langkah - 1).append(" langkah.\n");
        return 0;
    }
}
