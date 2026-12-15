package lambdaExpressionWithParameterAndReturnType;


interface circle2 {
	double area(int r);
}

public class Circle1 {
	public static void main(String[] args) {
		circle2 c1 = (int r) -> {
			double pi = 3.14;
			double res = pi * r * r;
			return res;

		};
		System.out.println(c1.area(5));
	}
}
