package Abstract_class;

abstract class Sector
{
    abstract void area();
}

class Shape8 extends Sector
{
    void area()
    {
        double r = 5;
        double theta = Math.PI / 2;
        double res = 0.5 * r * r * theta;
        System.out.println("Sector area = " + res);
    }
}

public class Main8
{
    public static void main(String[] args)
    {
        Shape8 s = new Shape8();
        s.area();
    }
}