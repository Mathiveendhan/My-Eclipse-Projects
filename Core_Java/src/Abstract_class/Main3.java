package Abstract_class;

abstract class Square
{
    abstract void area();
}

class Shape3 extends Square
{
    void area()
    {
        double a = 5;
        double res = a * a;
        System.out.println("Square area = " + res);
    }
}

public class Main3
{
    public static void main(String[] args)
    {
        Shape3 s = new Shape3();
        s.area();
    }
}