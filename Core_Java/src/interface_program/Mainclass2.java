package interface_program;

interface Sample2{
	void disp();
	void test();
}
abstract class Demo2 implements Sample2{
	public void disp() {
		System.out.println("Hi");
	}
}
class Tester2 extends Demo2{
	public void test() {
		System.out.println("hello");
	}
}
public class Mainclass2 {
 public static void main(String[] args) {
	Tester2 t1=new Tester2();
	t1.disp();
	t1.test();
}
}
