package Array;

public class printAllOccurenceOf2 {
		 public static void main(String[] args) {
			int[] arr= {6,4,5,3,2,7,2,8,2};
			boolean b=false;
			for(int i=0;i<arr.length;i++) {
				if(arr[i]==2) {
					System.out.println(i);
					b=true;
					//break;
				}
			}
			if(!b) {
			System.out.println("not found");
			}
		}
}
