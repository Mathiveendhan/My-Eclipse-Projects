package lambdaExpression;


interface circle{
	void area();
}
public class areaOfCircle {
	public static void main(String[] args) {
		circle c1=()->{
			int r=5;
			double pi=3.14;
			double res=pi*r*r;
			System.out.println(res);
		};
		c1.area();
	}
}
