package matrix_problem_2D_Array;

public class MinMax_SumOfValue_ForEachRow {
	public static void main(String[] args) {
		int[][] arr = { 
				{ 7, 2, 15, 4 }, 
				{ 12, 1, 9, 14 }, 
				{ 3, 16, 6, 11 }, 
				{ 10, 5, 13, 8 } 
			};

		int max = 0, min = Integer.MAX_VALUE;
		for (int i = 0; i < arr.length; i++) {
			int sum = 0;
			for (int j = 0; j < arr[0].length; j++) {
				sum += arr[i][j];
			}
			if (max < sum) {
				max = sum;
			}
			if (min > sum) {
				min = sum;
			}
		}
		System.out.println("max:" + max);
		System.out.println("min:" + min);

	}
}
