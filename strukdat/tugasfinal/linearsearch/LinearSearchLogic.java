public class LinearSearchLogic {

    // Linear search dari depan.
    // Return: posisi (1-based), 0 jika tidak ditemukan.
    public static int searchingLinearfrominFront(int[] data, int key) {
        int k = 0;
        int n = data.length;
        boolean ketemu = false;

        while (k < n && ketemu == false) {
            if (key == data[k]) {
                ketemu = true;
            } else {
                k += 1;
            }
        }

        if (ketemu)
            return k + 1;   // 1-based
        else
            return 0;
    }

    // Linear search dari belakang.
    // Return: posisi (1-based), 0 jika tidak ditemukan.
	public static int searchingLinearfromBehind(int[] data, int key) {
		int k = data.length - 1;

		while (k >= 0) {
			if (key == data[k]) {
				// posisi dari belakang (1-based)
				return data.length - k;
			} else {
				k -= 1;
			}
		}
		return 0;  // tidak ditemukan
	}
}
