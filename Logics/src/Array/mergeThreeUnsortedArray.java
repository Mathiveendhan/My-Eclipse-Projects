package Array;

import java.util.Arrays;

public class mergeThreeUnsortedArray {
	    public static void main(String[] args) {
	        int[] a1 = {3, 2, 5};
	        int[] a2 = {6, 7, 1, 3};
	        int[] a3 = {4, 8, 2, 3};

	        int[] temp = new int[a1.length + a2.length + a3.length];

	        System.arraycopy(a1, 0, temp, 0, a1.length);
	        System.arraycopy(a2, 0, temp, a1.length, a2.length);
	        System.arraycopy(a3, 0, temp, a1.length + a2.length, a3.length);

	        Arrays.sort(temp);

	        System.out.println(Arrays.toString(temp));
	    }
}
