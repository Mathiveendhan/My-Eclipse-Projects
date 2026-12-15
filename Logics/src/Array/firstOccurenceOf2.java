package Array;

public class firstOccurenceOf2 {
 public static void main(String[] args) {
	int[] arr= {6,4,5,3,2,7,2,8,2};
	for(int i=0;i<arr.length;i++) {
		if(arr[i]==2) {
			System.out.println(i);
			//break;
			return;
		}
	}
	System.out.println("not found");
}
} 
