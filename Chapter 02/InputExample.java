import java.util.Scanner;
public class InputExample {
	    public static void main(String[] args) {
	        // Step 1 & 2: Import and Create Scanner Object
	        Scanner sc = new Scanner(System.in);
	        // Step 3: Read Input
	        System.out.print("Enter your name: ");
	        String name = sc.nextLine();
	        System.out.print("Enter your age: ");
	        int age = sc.nextInt();
	        System.out.print("Enter your marks: ");
	        float marks = sc.nextFloat();
	        // Step 4: Display Output
	        System.out.println("\n--- User Details ---");
	        System.out.println("Name  : " + name);
	        System.out.println("Age   : " + age);
	        System.out.println("Marks : " + marks);
	    }
}