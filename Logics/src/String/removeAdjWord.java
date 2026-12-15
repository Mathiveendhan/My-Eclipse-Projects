package String;

public class removeAdjWord {
		public static void main(String[] args) {
			String str="hi hi how are are hi you you";
			String[] ch=str.split(" ");
			for(int i=0;i<ch.length-1;i++) {
			if(!ch[i].equals(ch[i+1])) {
				System.out.print(ch[i]+" ");
			}
				
			}
			System.out.print(ch[ch.length-1]);
		}

}
