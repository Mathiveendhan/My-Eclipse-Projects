package Array;

public class lastOccurenceOf2 {
	 public static void main(String[] args) {
		int[] arr= {6,4,5,3,2,7,2,8,2};
		for(int i=arr.length-1;i>=0;i--) {
			if(arr[i]==2) {
				System.out.println(i);
				//break;
				return;
			}
		}
		System.out.println("not found");
	}
}
