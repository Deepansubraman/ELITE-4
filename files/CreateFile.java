package files;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CreateFile {
    public static void main(String[] args) {
        try {
            File file = new File("C:\\Users\\Pretish S.S(Deepan)\\OneDrive\\Desktop\\java\\ELITE 4\\files\\App.txt");
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }
            FileWriter er=new FileWriter(file);
            er.write("This is a sample file created using Java.");
            er.close();

        } catch (IOException e) {
            System.out.println(e);
            
        }
    }
}
 