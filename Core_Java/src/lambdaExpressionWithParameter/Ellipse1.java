package lambdaExpressionWithParameter;

interface Ellipse {
	void area(int a, int b);
}

class Ellipse1 {
	public static void main(String[] args) {
		Ellipse e1 = (int a, int b) -> {
			double pi = 3.142;
			double res = pi * a * b;
			System.out.println(res);
		};
		e1.area(8, 9);
	}
}
