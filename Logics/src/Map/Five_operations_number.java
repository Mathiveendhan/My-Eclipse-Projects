package Map;

import java.util.LinkedHashMap;
import java.util.Map;

public class Five_operations_number {
		static int max=0;
		static int result;
		public static void main(String[] args) {
			int[] arr={1,2,2,3,3,3,4,5,5,6};
			Map<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
			for(int no:arr) {
				map.put(no, map.getOrDefault(no, 0) + 1);
			}
			map.forEach((key,value)->System.out.println(key+" "+value));
			
			
			System.out.println("//remove duplicate");
			map.forEach((key,value)->System.out.println(key));
			System.out.println("///print unique");
			map.forEach((key,value)->{
				if(value==1)
				System.out.println(key);
			});
			System.out.println("//maximum");
			map.forEach((key,value)->{
				if(value>max) {
					max=value;
					result=key;
					}
				});
			System.out.println(result);
			System.out.println("//print duplicate");
			map.forEach((key,value)->{
				if(value>1)
					System.out.println(key);
					
				});
			}

}
