package lambdaExpression;

interface Parallelogram {
	void area();
}

class parallelogram1 {
	public static void main(String[] args) {
		Parallelogram p1 = () -> {
			int b = 8;
			int h = 6;
			int res = b * h;
			System.out.println(res);
		};
		p1.area();
	}
}