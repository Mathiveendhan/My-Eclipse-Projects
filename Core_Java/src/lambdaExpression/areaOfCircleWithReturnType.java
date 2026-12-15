package lambdaExpression;

interface circle3 {
	double area();
}

public class areaOfCircleWithReturnType {
	public static void main(String[] args) {
		circle3 c1 = () -> {
			int r = 5;
			double pi = 3.14;
			double res = pi * r * r;
			return res;

		};
		System.out.println(c1.area());
	}
}