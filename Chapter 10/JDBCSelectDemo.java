import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class JDBCSelectDemo
{
    public static void main(String[] args)
    {
        // Database connection details
        String url = "jdbc:mysql://localhost:3306/CollegeDB";
        String username = "root";
        String password = "root";

        try
        {
            // Step 1: Establish the database connection
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected Successfully!\n");

            // Step 2: Create a Statement object
            Statement stmt = con.createStatement();

            // Step 3: Execute the SELECT query
            String sql = "SELECT * FROM Student";
            ResultSet rs = stmt.executeQuery(sql);

            // Step 4: Display the records
            System.out.println("Student Records");
            System.out.println("----------------------------------------");
            System.out.printf("%-10s %-15s %-10s%n",
                    "Roll No", "Name", "Branch");
            System.out.println("----------------------------------------");

            while (rs.next())
            {
                System.out.printf("%-10d %-15s %-10s%n",
                        rs.getInt("RollNo"),
                        rs.getString("Name"),
                        rs.getString("Branch"));
            }

            // Step 5: Close all resources
            rs.close();
            stmt.close();
            con.close();

            System.out.println("\nConnection Closed Successfully!");
        }
        catch (Exception e)
        {
            System.out.println("Error : " + e.getMessage());
        }
    }
}