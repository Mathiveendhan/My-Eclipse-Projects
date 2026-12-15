package lambdaExpressionWithParameterAndReturnType;

interface Parallelogram {
	double area(int b, int h);
}

class Parallelogram1 {
	public static void main(String[] args) {
		Parallelogram p1 = (int b, int h) -> {
			int res = b * h;
			return (res);
		};
		System.out.println(p1.area(2, 3));
	}
}