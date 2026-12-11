import java.util.Random;
public class RandomExample {
 public static void main(String[] args) {
 // Create a Random object
 Random rand = new Random();
 // Generate a random integer
 int randomInt = rand.nextInt();
 System.out.println("Random Integer: " + randomInt);
 // Generate a random integer between 0 and 49
 int randomIntBound = rand.nextInt(50);
 System.out.println("Random Integer (0-49): " + randomIntBound);
 // Generate a random double
 double randomDouble = rand.nextDouble();
 System.out.println("Random Double: " + randomDouble);
 // Generate a random float
 float randomFloat = rand.nextFloat();
 System.out.println("Random Float: " + randomFloat);
 // Generate a random long
 long randomLong = rand.nextLong();
 System.out.println("Random Long: " + randomLong);
 // Generate a random boolean
 boolean randomBool = rand.nextBoolean();
 System.out.println("Random Boolean: " + randomBool);
 // Using a seed for reproducible results
 Random seededRand = new Random(12345);
 System.out.println("Seeded Random Int (0-99): " 
 +seededRand.nextInt(100));
    }
}