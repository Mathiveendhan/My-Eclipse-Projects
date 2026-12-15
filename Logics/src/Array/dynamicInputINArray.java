package Array;

import java.util.*;
public class dynamicInputINArray {
 public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the input size:");
	int n=sc.nextInt();
	int[] arr=new int[n];
	System.out.println("enter the elements:");
	for(int i=0;i<arr.length;i++) {
		arr[i]=sc.nextInt();
	}
	sc.close();
	System.out.println("the elements are");
	for(int a:arr) {
		System.out.print(a+" ");
	}
}
}
