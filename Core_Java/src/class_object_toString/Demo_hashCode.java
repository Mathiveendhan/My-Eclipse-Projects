package class_object_toString;

public class Demo_hashCode {
	public int hashCode() {
		return 12345678;
	}
	public static void main(String[] args) {
		Demo_hashCode d1=new Demo_hashCode();
		System.out.println(d1.hashCode());
		Demo_hashCode d2=new Demo_hashCode();
		System.out.println(d2.hashCode());		
		Demo_hashCode d3=new Demo_hashCode();
		System.out.println(d3.hashCode());
	}
}
