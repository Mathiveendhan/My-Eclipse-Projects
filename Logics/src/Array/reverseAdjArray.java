package Array;

public class reverseAdjArray {
 public static void main(String[] args) {
	 		int[] a= {1,1,2,2,2,3,3,1,2};
	 		for(int i=0;i<a.length-1;i++) {
	 			if(a[i]!=a[i+1]) {
	 				System.out.print(a[i]+" ");
	 			}
	 		}
	 		System.out.print(a[a.length-1]);
   }
}
