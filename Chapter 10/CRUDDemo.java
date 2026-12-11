import java.sql.*;

public class CRUDDemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/CollegeDB";
        String username = "root";
        String password = "root";

        try {
            // Establish connection
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected Successfully!\n");

            // ---------------- INSERT ----------------
            String insertQuery =
                    "INSERT INTO Student(RollNo, Name, Branch) VALUES (?, ?, ?)";

            PreparedStatement pstmt = con.prepareStatement(insertQuery);

            pstmt.setInt(1, 104);
            pstmt.setString(2, "Riya");
            pstmt.setString(3, "AI");

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Record Inserted Successfully!\n");

            // ---------------- READ ----------------
            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM Student");

            System.out.println("Student Records");
            System.out.println("-------------------------------------");
            System.out.printf("%-10s %-15s %-10s%n",
                    "RollNo", "Name", "Branch");
            System.out.println("-------------------------------------");

            while (rs.next()) {

                System.out.printf("%-10d %-15s %-10s%n",
                        rs.getInt("RollNo"),
                        rs.getString("Name"),
                        rs.getString("Branch"));
            }

            // ---------------- UPDATE ----------------
            String updateQuery =
                    "UPDATE Student SET Branch=? WHERE RollNo=?";

            pstmt = con.prepareStatement(updateQuery);

            pstmt.setString(1, "AIML");
            pstmt.setInt(2, 102);

            rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("\nRecord Updated Successfully!");

            // ---------------- DELETE ----------------
            String deleteQuery =
                    "DELETE FROM Student WHERE RollNo=?";

            pstmt = con.prepareStatement(deleteQuery);

            pstmt.setInt(1, 103);

            rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Record Deleted Successfully!");

            // ---------------- FINAL DATA ----------------
            System.out.println("\nUpdated Student Records");

            rs = stmt.executeQuery("SELECT * FROM Student");

            System.out.println("-------------------------------------");
            System.out.printf("%-10s %-15s %-10s%n",
                    "RollNo", "Name", "Branch");
            System.out.println("-------------------------------------");

            while (rs.next()) {

                System.out.printf("%-10d %-15s %-10s%n",
                        rs.getInt("RollNo"),
                        rs.getString("Name"),
                        rs.getString("Branch"));
            }

            // Close resources
            rs.close();
            stmt.close();
            pstmt.close();
            con.close();

            System.out.println("\nConnection Closed Successfully.");

        } catch (SQLException e) {

            System.out.println("Error : " + e.getMessage());

        }
    }
}