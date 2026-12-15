package lambdaExpressionWithParameter;

interface square {
	void area(int a);
}

class Square1 {
	public static void main(String[] args) {
		square s1 = (int a) -> {
			int res = a * a;
			System.out.println(res);
		};
		s1.area(6);
	}
}