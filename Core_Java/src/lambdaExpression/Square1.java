package lambdaExpression;

interface Square {
	void area();
}

class Square1 {
	public static void main(String[] args) {
		Square s1 = () -> {
			int a = 7;
			int res = a * a;
			System.out.println(res);
		};
		s1.area();
	}
}