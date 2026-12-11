import java.io.FileOutputStream;
import java.io.IOException;

class FileOutputStreamExample {
 public static void main(String[] args) {
  try {
   FileOutputStream fos = new FileOutputStream("output.txt");
   String text = "Welcome to Java I/O Streams";
   byte[] data = text.getBytes();  // Convert string into bytes
   fos.write(data); // Write data to file
   fos.close(); // Close the file
   System.out.println("Data written successfully.");
      } 
   catch (IOException e) {
    e.printStackTrace();
     }
    }
   }