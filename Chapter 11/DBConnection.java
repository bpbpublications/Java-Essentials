import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection
{
    private static final String URL =
            "jdbc:mysql://localhost:3306/LibraryDB";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";
    public static Connection getConnection()
    {
        Connection con = null;
        try
        {
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        }
        catch (SQLException e)
        {
            System.out.println("Database Connection Failed!");
            System.out.println(e.getMessage());
        }
        return con;
    }
}
