package lambdaExpressionWithParameter;

interface Parallelogram {
	void area(int b, int h);
}

class Parallelogram1 {
	public static void main(String[] args) {
		Parallelogram p1 = (int b, int h) -> {
			int res = b * h;
			System.out.println(res);
		};
		p1.area(2, 3);
	}
}