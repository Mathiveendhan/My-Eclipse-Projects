package Numbers;

public class fixxBuzz {
public static void main(String[] args) {
	//Scanner sc=new Scanner(System.in);
	//int n=sc.nextInt();
	//sc.close();
	int n=3;
	if(n%3==0) {
		System.out.println("fizzbuzz");
	}else if(n%5==0) {
		System.out.println("buzzfizz");
	}
	if(n%3==0 && n%5==0) {
		System.out.println("fizzbuzzbuzzfizz");
	}
 }
}
