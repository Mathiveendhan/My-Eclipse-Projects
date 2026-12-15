package Array;

import java.util.Arrays; // java.lang alla, java.util
public class mergeTwoUnsortedArray {
    public static void main(String[] args) {
        int[] a1 = {5, 3, 12};
        int[] a2 = {2, 4, 6};
        int[] t = new int[a1.length + a2.length];
        System.arraycopy(a1, 0, t, 0, a1.length);
        System.arraycopy(a2, 0, t, a1.length, a2.length);
        Arrays.sort(t);
        System.out.println(Arrays.toString(t));
    }
}