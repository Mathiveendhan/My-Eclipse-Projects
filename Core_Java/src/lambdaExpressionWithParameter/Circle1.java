package lambdaExpressionWithParameter;

interface circle1 {
	void area(int r);
}

public class Circle1 {

	public static void main(String[] args) {
		circle1 c1 = (int r) -> {
			double pi = 3.14;
			double res = pi * r * r;
			System.out.println(res);
		};
		c1.area(5);
	}
}
