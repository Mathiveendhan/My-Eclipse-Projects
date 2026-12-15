package lambdaExpression;

interface Sector {
	void area();
}

class Sector1 {
	public static void main(String[] args) {
		Sector s1 = () -> {
			int r = 2;
			int theta = 60;
			double res = 0.5 * r * r * theta;
			System.out.println(res);
		};
		s1.area();
	}
}