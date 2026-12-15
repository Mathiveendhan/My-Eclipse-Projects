package lambdaExpression;

interface Trapezoid {
	void area();
}

class Trapezoid1 {
	public static void main(String[] args) {
		Trapezoid t1 = () -> {
			int a = 2;
			int b = 3;
			int h = 5;
			double res = 0.5 * (a + b) * h;
			System.out.println(res);
		};
		t1.area();
	}
}