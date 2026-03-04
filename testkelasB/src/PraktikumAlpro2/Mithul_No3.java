package PraktikumAlpro2;

public class Mithul_No3 {
	public static void main(String[] args) {
        int[] array = {2, 5, 12, 18, 5, 26, 13, 65, 72, 10};
        int target = 5;

        int[] index = linearSearch(array, target);
        for(int i = 0; i < array.length; i++) {
//        	if(index) {
        		
        	
        }
	}
    public static int[] linearSearch(int[] array, int target) {
    	int sum = 0;
        int[] ganda = new int[sum];
        for (int i = array.length - 1; i >= 0; i--) {
            if (array[i] == target) {
                 ganda[sum] = i;
                 sum++;
            }
            else {
                i -= 1;
            }
        }
        
        return ganda;
    }
}
