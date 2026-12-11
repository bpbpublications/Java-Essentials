import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
class BufferedReaderWriterExample {
 public static void main(String[] args) {
  try {
    // Writing data to file using BufferedWriter
    BufferedWriter bw = 
    new BufferedWriter(new FileWriter("buffered.txt"));
    bw.write("BufferedWriter writes text efficiently.");
    bw.newLine();
    bw.write("It reduces disk I/O operations.");
    bw.close();
    // Reading data from file using BufferedReader
    BufferedReader br = 
    new BufferedReader(new FileReader("buffered.txt"));
    String line;
    while ((line = br.readLine()) != null) {
     System.out.println(line);
     }
    br.close();
    } 
    catch (IOException e) {
            e.printStackTrace();
        }
    }
}