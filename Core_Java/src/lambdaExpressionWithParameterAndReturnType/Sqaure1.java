package lambdaExpressionWithParameterAndReturnType;

interface square {
	int area(int a);
}

class Square1 {
	public static void main(String[] args) {
		square s1 = (int a) -> {
			int res = a * a;
			return res;
		};
		System.out.println(s1.area(5));
	}
}