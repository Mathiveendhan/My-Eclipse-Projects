package Abstract_class;

abstract class Trapezoid
{
    abstract void area();
}

class Shape extends Trapezoid
{
    void area()
    {
        double a = 5;
        double b = 10;
        double h = 4;
        double res = 0.5 * (a + b) * h;
        System.out.println("Trapezoid area = " + res);
    }
}

public class Main6
{
    public static void main(String[] args)
    {
        Shape s = new Shape();
        s.area();
    }
}