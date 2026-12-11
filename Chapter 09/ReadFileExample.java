import java.io.FileInputStream;
import java.io.IOException;
public class ReadFileExample {
 public static void main(String[] args) {
  try (FileInputStream fin = new FileInputStream("sample.txt")) {
    int i;
    while ((i = fin.read()) != -1) {
     System.out.print((char) i); // Convert byte to character
        }
    } 
    catch (IOException e) {
     System.out.println("An error occurred: " + e);
        }
    }
}
