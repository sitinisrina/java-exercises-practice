package ETS_Ulang;

public class No_2 {


    public static int findNearestDistance(int[] arr, int x, int y) {
        int minDistance = Integer.MAX_VALUE;
        int lastIndexX = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                if (lastIndexX != -1 && i - lastIndexX < minDistance) {
                    minDistance = i - lastIndexX;
                }
                lastIndexX = i;
            } else if (arr[i] == y) {
                if (lastIndexX != -1 && i - lastIndexX < minDistance) {
                    minDistance = i - lastIndexX;
                }
            }
        }

        return minDistance;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 4, 8, 2, 5, 7, 6, 9};
        int x = 3;
        int y = 5;
        int nearestDistance = findNearestDistance(arr, x, y);
        System.out.println("jarak terdekat antara 2 elemen " + x + " dan " + y + " adalah: " + nearestDistance);
    }
}

