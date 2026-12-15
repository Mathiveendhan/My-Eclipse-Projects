package Array;

import java.util.Arrays;

public class mergeTwoArrayWIthoutInBuilt {

	    public static void main(String[] args) {
	        int[] a1 = {5, 3, 1};
	        int[] a2 = {2, 4, 6};
	        
	        int[] t = new int[a1.length + a2.length];
	        int j = 0;
	        
	        for (int x : a1) {
	            t[j++] = x;
	        }
	        for (int y : a2) {
	            t[j++] = y;
	        }
	        
	        Arrays.sort(t);
	        System.out.println(Arrays.toString(t));
	    }
}
