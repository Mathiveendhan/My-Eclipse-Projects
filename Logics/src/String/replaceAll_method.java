package String;

public class replaceAll_method {
  public static void main(String[] args) {
	  String s="hi1567823 hello123 how123 are123 you";
	  System.out.println(s.replaceAll("[0-9]", ""));
	  
	  String str="hi1567823 hello123 how123 are123 you";
	  System.out.println(str.replaceAll("[a-z]", ""));
	  
	  String st="hi1567823$%^& hello123@#$%^& how123#$%^& are123)(*&^% you@#$%^";
	  System.out.println(st.replaceAll("[^a-z0-9 ]", ""));
	  
	  String stt="hi1567823$%^& hello123@#$%^& how123#$%^& are123)(*&^% you@#$%^";
	  System.out.println(stt.replaceAll("[^a-z ]", ""));
	  
	  
	  String sttr="hi hello how are you";
	  System.out.println("consonents: "+sttr.replaceAll("[aeiou ]", ""));
	  
	  String sttrr="hi hello how are you";
	  System.out.println("Vowles: "+sttrr.replaceAll("[^aeiou]", ""));
	  
	  
	  //System.out.println(s.replaceAll("[0-9]", "*"));
	  //s=s.replaceAll("[0-9]", "*");
	  System.out.println(s);
  }
}
