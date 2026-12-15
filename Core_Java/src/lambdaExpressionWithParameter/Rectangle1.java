package lambdaExpressionWithParameter;

interface rectangle {
	void area(int w, int h);
}

class Rectangle1 {
	public static void main(String[] args) {
		rectangle r1 = (int w, int h) -> {
			int res = (w * h);
			System.out.println(res);
		};
		r1.area(2, 3);
	}
}