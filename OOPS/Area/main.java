package OOPS.Area;

public class main {
    public static void main(String[] args) {
        Area a = new Area(5, 3);
        Perimeter p = new Perimeter(5, 3);

        System.out.println("Area: " + a.getArea());
        System.out.println("Perimeter: " + p.getPerimeter());
    }
}
