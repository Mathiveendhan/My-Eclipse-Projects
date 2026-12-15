package Array;

public class ArrayPattern {
 public static void main(String[] args) {
	int[] arr= {1,2,3,4,5,6};
	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
	}
	System.out.println();
	for(int i=arr.length-1;i>=0;i--) {
		System.out.print(arr[i]+" ");
	}
	System.out.println();

	for(int i=0;i<arr.length/2;i++) {
		System.out.print(arr[i]+" ");
	}
	System.out.println();
	for(int i=arr.length/2;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
	}
	System.out.println();
	for(int i=(arr.length/2)-1;i>=0;i--) {
		System.out.print(arr[i]+" ");
	}
	System.out.println();
	for(int i=arr.length-1;i>=arr.length/2;i--) {
		System.out.print(arr[i]+" ");
	}
	System.out.println();
	for(int i=0;i<arr.length;i++) {
		if(arr[i]%2==1) {
		System.out.print(arr[i]+" ");
	  } 
	}
	System.out.println();
	for(int i=0;i<arr.length;i++) {
		if(arr[i]%2==0) {
		System.out.print(arr[i]+" ");
	  } 
	}
	System.out.println();
	int s=0;
	for(int i=0;i<arr.length;i++) {
		s+=arr[i];
	  }
	System.out.println();
	System.out.println("SUM:"+s);
	int p=1;
	for(int i=0;i<arr.length;i++) {
		p*=arr[i];
	  }
	System.out.println("PRODUCT:"+p);
	int count=0;
	for(int i=0;i<arr.length;i++) {
		count++;
	}
	System.out.println("COUNT:"+count);
	
	int eCount=0,oCount=0;
	for(int i:arr) {
		if(i%2==0) {
			eCount++;
		}else {
			oCount++;
		}
	}
	System.out.println("Even count"+eCount);
	System.out.println("Odd count"+oCount);
	}
 
}
