package matrix_problem_2D_Array;

import java.util.Arrays;

public class sortEachRow {
	public static void main(String[] args) {
		int[][] arr = { 
				{ 7, 2, 15, 4 }, 
				{ 12, 1, 9, 14 }, 
				{ 3, 16, 6, 11 }, 
				{ 10, 5, 13, 8 } 
			};
		
		for(int[] a:arr) {
			Arrays.sort(a);
		}
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}
}
