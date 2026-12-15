package String;

public class charUpperToLower_LowerToUpper {
	static String check(String s){
        char[] ch=s.toCharArray();
        for(int i=0;i<s.length();i++){
            if(ch[i]>=65 && ch[i]<=90){
                ch[i]=(char)(ch[i]+32);
            }else{
                ch[i]=(char)(ch[i]-32);
            }
        }
        return new String(ch);
    }
    public static void main(String[] args) {
        System.out.println(check("MetHOd"));
        //System.out.println(check("JAva"));

    }
}
