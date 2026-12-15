package lambdaExpression;

interface Circle {
	void area();
}

class Circle1 {
	public static void main(String[] args) {
		Circle c1 = () -> {
			int r = 5;
			double pi = 3.14;
			double res = pi * r * r;
			System.out.println(res);
		};
		c1.area();
	}
}
