package ex_20_Abstraction;

public class Lab03_Interface {
    public static void main(String[] args) {
        Rectangle r1= new Rectangle();
        r1.getArea(10,25);

        Triangle t1= new Triangle();
        t1.getArea(10,25);
    }

}

interface Polygon{
    void getArea(int length , int breadth);
}
class Rectangle implements Polygon{

    @Override
    public void getArea(int length, int breadth) {
        System.out.println("Rectangle area="+ length*breadth);
    }
}
class Triangle implements Polygon{

    @Override
    public void getArea(int length, int breadth) {
        System.out.println("Triangle area="+ 0.5*length*breadth);
    }
}
