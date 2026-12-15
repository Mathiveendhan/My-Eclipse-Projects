package Abstract_class;

abstract class Triangle
{
    abstract void area();
}

class Shape2 extends Triangle
{
    void area()
    {
        double b = 10;
        double h = 5;
        double res = 0.5 * b * h;
        System.out.println("Triangle area = " + res);
    }
}

public class Main2
{
    public static void main(String[] args)
    {
        Shape2 s = new Shape2();
        s.area();
    }
}
