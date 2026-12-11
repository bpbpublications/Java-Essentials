import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
class FileReaderWriterExample {
 public static void main(String[] args) {
  try {
  // Writing data to file using FileWriter
  FileWriter fw = new FileWriter("sample.txt");
  fw.write("Java FileWriter writes character data to a file");
  fw.close();
  // Reading data from file using FileReader
  FileReader fr = new FileReader("sample.txt");
  int ch;
  while ((ch = fr.read()) != -1) {
   System.out.print((char) ch);
   }
   fr.close();
  } catch (IOException e) {
    e.printStackTrace();
        }
    }
}