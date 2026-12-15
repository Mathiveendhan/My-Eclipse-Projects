package Abstract_class;

abstract class Parallelogram
{
    abstract void area();
}

class Shape5 extends Parallelogram
{
    void area()
    {
        double b = 8;
        double h = 5;
        double res = b * h;
        System.out.println("Parallelogram area = " + res);
    }
}

public class Main5
{
    public static void main(String[] args)
    {
        Shape5 s = new Shape5();
        s.area();
    }
}
