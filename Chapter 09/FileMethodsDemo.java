import java.io.File;
import java.io.IOException;

public class FileMethodsDemo {
    public static void main(String[] args) {
        try {
            // Creating a File object
            File file = new File("Student.txt");

            // Creating the file if it does not exist
            if (file.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }

            // Displaying file information
            System.out.println("\n--- File Information ---");
            System.out.println("File Name          : " + file.getName());
            System.out.println("File Path          : " + file.getPath());
            System.out.println("Absolute Path      : " + file.getAbsolutePath());
            System.out.println("File Exists        : " + file.exists());
            System.out.println("Is File            : " + file.isFile());
            System.out.println("Is Directory       : " + file.isDirectory());
            System.out.println("Can Read           : " + file.canRead());
            System.out.println("Can Write          : " + file.canWrite());
            System.out.println("File Size (Bytes)  : " + file.length());
        } 
        catch (IOException e) {
            System.out.println("An error occurred while creating the file.");
            e.printStackTrace();
        }
    }
}