package lambdaExpression;

interface Triangle {
	void area();
}

class Triangle1 {
	public static void main(String[] args) {
		Triangle t1 = () -> {
			int b = 6;
			int h = 2;
			double res = 0.5 * b * h;
			System.out.println(res);
		};
		t1.area();
	}
}