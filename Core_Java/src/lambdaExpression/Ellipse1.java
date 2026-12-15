package lambdaExpression;

interface Ellipse {
	void area();
}

class Ellipse1 {
	public static void main(String[] args) {
		Ellipse e1 = () -> {
			int a = 5;
			int b = 7;
			double pi = 3.14;
			double res = pi * a * b;
			System.out.println(res);
		};
		e1.area();
	}
}
