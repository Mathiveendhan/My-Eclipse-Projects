package lambdaExpressionWithParameterAndReturnType;

interface Rectangle {
	int area(int w, int h);
}

class Rectangel1 {
	public static void main(String[] args) {
		Rectangle r1 = (int w, int h) -> {
			int res = w * h;
			return res;
		};
		System.out.println(r1.area(5, 4));
	}
}
