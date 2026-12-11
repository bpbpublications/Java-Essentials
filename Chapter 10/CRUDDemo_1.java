import java.sql.*;

public class CRUDDemo_1 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/CollegeDB";
        String user = "root", password = "root";

        try (Connection con = DriverManager.getConnection(url, user, password)) {
            System.out.println("Database Connected Successfully!");

            // CREATE
            String sql = "INSERT INTO Student VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 104);
                ps.setString(2, "Bob");
                ps.setString(3, "AI");
                ps.executeUpdate();
                System.out.println("Record Inserted.");
            }

            // READ
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                while (rs.next())
                    System.out.println(rs.getInt("RollNo") + "  "
                        + rs.getString("Name") + "  "
                        + rs.getString("Branch"));
            }

            // UPDATE
            sql = "UPDATE Student SET Branch=? WHERE RollNo=?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, "AIML");
                ps.setInt(2, 102);
                ps.executeUpdate();
                System.out.println("Record Updated.");
            }

            // DELETE
            sql = "DELETE FROM Student WHERE RollNo=?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 103);
                ps.executeUpdate();
                System.out.println("Record Deleted.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}