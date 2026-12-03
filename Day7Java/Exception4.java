
import java.io.*;

public class Exception4 {

    static void readFile() throws IOException {
        try (FileReader file = new FileReader("data.txt")) {
            System.out.println("File opened successfully.");
        }
    }

    public static void main(String[] args) {

        try {
            readFile();

        } catch (IOException e) {
            System.out.println("Error: Unable to open the file.");

        } finally {
            System.out.println("Program executed.");
        }
    }
}
