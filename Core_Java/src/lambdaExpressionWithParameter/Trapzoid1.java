package lambdaExpressionWithParameter;

interface Trapezoid {
	void area(int a, int b, int h);
}

class Trapzoid1 {
	public static void main(String[] args) {
		Trapezoid t1 = (int a, int b, int h) -> {
			double res = 0.5 * (a + b) * h;
			System.out.println(res);
		};
		t1.area(8, 3, 4);
	}
}