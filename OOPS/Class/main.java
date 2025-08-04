package OOPS.Class;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        oops[] students = new oops[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for student " + (i + 1) + ":");
            System.out.print("Enter roll number: ");
            int rollNumber = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            students[i] = new oops(rollNumber, name, marks);
        }

        System.out.println("\nStudent Details:");
        for (oops student : students) {
            student.getDetails();
            System.out.println();
        }

        sc.close();
    }
}