
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileHandlingDemo {
    public static void main(String[] args) {

        try {
            // Writing data into a file
            FileWriter writer = new FileWriter("student.txt");

            writer.write("Student Name: Sana\n");
            writer.write("Department: CSBS\n");
            writer.write("College: Panimalar Engineering College");

            writer.close();

            System.out.println("Data written successfully!");

            // Reading data from the file
            FileReader reader = new FileReader("student.txt");

            int ch;

            System.out.println("\nReading File Data:");

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();
        }
        catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
