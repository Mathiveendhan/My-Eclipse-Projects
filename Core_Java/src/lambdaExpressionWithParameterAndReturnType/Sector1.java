package lambdaExpressionWithParameterAndReturnType;

interface Sector {
	double area(int r);
}

class Sector1 {
	public static void main(String[] args) {
		Sector s1 = (int r) -> {
			double theta = 90;
			double res = 0.5 * r * r * theta;
			return (res);
		};
		System.out.println(s1.area(5));
	}
}
