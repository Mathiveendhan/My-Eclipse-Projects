package Abstract_class;

abstract class Rectangle
{
    abstract void area();
}

class Shape4 extends Rectangle
{
    void area()
    {
        double w = 10;
        double h = 5;
        double res = w * h;
        System.out.println("Rectangle area = " + res);
    }
}

public class Main4
{
    public static void main(String[] args)
    {
        Shape4 s = new Shape4();
        s.area();
    }
}