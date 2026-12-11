import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
public class ViewBooks extends JFrame
{
    JTable table;
    DefaultTableModel model;
    JButton btnClose;
    public ViewBooks()
    {
        setTitle("View Books");
        setSize(800,400);
        setLayout(new BorderLayout());
        model = new DefaultTableModel();
        model.addColumn("Book ID");
        model.addColumn("Title");
        model.addColumn("Author");
       
        model.addColumn("Category");
     
        model.addColumn("Quantity");
        table = new JTable(model);
        JScrollPane scrollPane =
                new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        btnClose = new JButton("Close");
        JPanel panel = new JPanel();
        panel.add(btnClose);
        add(panel, BorderLayout.SOUTH);
        loadBooks();
        btnClose.addActionListener(e -> dispose());

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }
    private void loadBooks()
    {
        try
        {
            Connection con =
                    DBConnection.getConnection();

            Statement stmt =
                    con.createStatement();
            ResultSet rs =
                    stmt.executeQuery("SELECT * FROM Book");
            while(rs.next())
            {
                model.addRow(new Object[]
                {
                    rs.getInt("BookID"),
                    rs.getString("Title"),
                    rs.getString("Author"),
                    
                    rs.getString("Category"),
                    
                    rs.getInt("Quantity")
                });
            }
            rs.close();
            stmt.close();
            con.close();
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }
}
