package lambdaExpression;

interface Rectangle {
	void area();
}

class Rectangle1 {
	public static void main(String[] args) {
		Rectangle R1 = () -> {
			int w = 5;
			int h = 5;
			int res = w * h;
			System.out.println(res);
		};
		R1.area();
	}
}
