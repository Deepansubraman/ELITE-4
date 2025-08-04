package OOPS.Area;

public class Area extends Rectangle {

    public Area(int length, int breadth) {
        // Instead of calling super(), we use the setter
        setDimensions(length, breadth);
    }

    public int getArea() {
        return length * breadth;
    }
}
