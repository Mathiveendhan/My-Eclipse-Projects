package String;

public class AnagramCheck {

	private static void anagram(String s1, String s2) {
		int[] arr=new int[128];
		for(char c1:s1.toCharArray()) {
			arr[c1]++;
		}
		for(char c2:s2.toCharArray()) {
			arr[c2]--;
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				System.out.println("Not a Anagram");
				return;
			}
		}
		System.out.println("Anagram");
	}

	public static void main(String[] args) {
		String s1 = "cat";
		String s2 = "are";
		anagram(s1, s2);
	}
}
