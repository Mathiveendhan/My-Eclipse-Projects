package String;

public class count_integers {
	public static void main(String[] args) {
		String s="hi4567 hello 876543how 1234567are 09876543you";
	    //System.out.println(s.replaceAll("[0-9]", "*"));
		s=s.replaceAll("[0-9]", "*");
		int count=0;
		for(char c:s.toCharArray()) {
			if(c=='*') {
				count++;
			}
		}
		System.out.println("count of integers in the string:"+count);
		
	}
}
