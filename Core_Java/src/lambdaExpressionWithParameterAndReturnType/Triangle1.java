package lambdaExpressionWithParameterAndReturnType;

interface Triangle {
	double area(int b, int h);
}

class Triangle1 {
	public static void main(String[] args) {
		Triangle t1 = (int b, int h) -> {
			double res = 0.5 * b * h;
			return res;
		};
		System.out.println(t1.area(2, 3));
	}
}
