package Abstract_class;

abstract class Circle
{
    abstract void area();
}

class Shape1 extends Circle
{
    void area()
    {
        double r = 5;
        double res = Math.PI * r * r;
        System.out.println("Circle area = " + res);
    }
}

public class Main1
{
    public static void main(String[] args)
    {
        Shape s = new Shape();
        s.area();
    }
}
