package lambdaExpressionWithParameterAndReturnType;

interface Ellipse {
	double area(int a, int b);
}

class Ellipse1 {
	public static void main(String[] args) {
		Ellipse e1 = (int a, int b) -> {
			double pi = 3.14;
			double res = pi * a * b;
			return res;
		};
		System.out.println(e1.area(10, 2));
	}
}