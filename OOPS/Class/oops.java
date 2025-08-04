package OOPS.Class;

public class oops {
    private int rollNumber;
    private String name;
    private int marks;

    public oops(int rollNumber, String name, int marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
    }

    public void getDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
    
    // Getters if needed
    public int getRollNumber() { return rollNumber; }
    public String getName() { return name; }
    public int getMarks() { return marks; }
}