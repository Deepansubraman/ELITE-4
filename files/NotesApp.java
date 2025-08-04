package files;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class NotesApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File file = new File("Notes.txt");

        System.out.println("Welcome to the Notes Application!");

        while (true) {
            System.out.println("\n1. Add a new Note");
            System.out.println("2. View all Notes");
            System.out.println("3. Delete Notes");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int n = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (n) {
                case 1:
                    System.out.println("Enter your note:");
                    String note = sc.nextLine();
                    try {
                        FileWriter writer = new FileWriter(file, true); 
                        writer.write(note + "\n");
                        writer.close();
                        System.out.println("Note added successfully!");
                    } catch (Exception e) {
                        System.out.println("Error writing to file: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        if (file.exists()) {
                            FileReader reader = new FileReader(file);
                            System.out.println("Your Notes:");
                            int ch;
                            while ((ch = reader.read()) != -1) {
                                System.out.print((char) ch);
                            }
                            reader.close();
                        } else {
                            System.out.println("No notes found.");
                        }
                    } catch (Exception e) {
                        System.out.println("Error reading file: " + e.getMessage());
                    }
                    break;

                case 3:
                    if (file.exists()) {
                        if (file.delete()) {
                            System.out.println("All notes deleted successfully!");
                        } else {
                            System.out.println("Failed to delete notes.");
                        }
                    } else {
                        System.out.println("No notes to delete.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting the application. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}
