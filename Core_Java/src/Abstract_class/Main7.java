package Abstract_class;

abstract class Ellipse
{
    abstract void area();
}

class Shape7 extends Ellipse
{
    void area()
    {
        double a = 4;
        double b = 3;
        double res = Math.PI * a * b;
        System.out.println("Ellipse area = " + res);
    }
}

public class Main7
{
    public static void main(String[] args)
    {
        Shape7 s = new Shape7();
        s.area();
    }
}