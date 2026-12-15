package String;
import java.util.*;
public class groupAnagram {
	public static void main(String[] args) {
		String[] s= {"eat","tea","tan","ate","nat","bat"};
		Map<String, ArrayList<String>> map=new HashMap<String,ArrayList<String>>();
		for(String str:s) {
			char[] ch=str.toCharArray();
			Arrays.sort(ch);
			String str1=new String(ch);
			map.putIfAbsent(str1, new ArrayList<String>());
			map.get(str1).add(str);
		}
//		map.forEach((a,b)->{
//			Collections.sort(b);
//		});
		List<List<String>> ans=new ArrayList<List<String>>(map.values());
		System.out.println(ans);
	}
}
