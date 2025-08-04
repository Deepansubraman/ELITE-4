package OOPS.Area;

public class Perimeter extends Rectangle {
    public Perimeter(int length,int breadth)
    {
       setDimensions(length,breadth);
    }
    public int getPerimeter()
    {
        return 2*(length+breadth);
    }
}
