import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class SearchBook extends JFrame implements ActionListener
{
    JLabel lblBookID, lblTitle, lblAuthor, 
            lblPrice, lblQuantity;
    JTextField txtBookID, txtTitle, txtAuthor,
               txtCategory,
                txtQuantity;
    JButton btnSearch, btnClear;
    public SearchBook()
    {
        setTitle("Search Book");
        setSize(500, 400);
        setLayout(new GridLayout(8, 2, 10, 10));
        lblBookID = new JLabel("Book ID");
        lblTitle = new JLabel("Book Title");
        lblAuthor = new JLabel("Author");

        lblCategory = new JLabel("Category");
 
        lblQuantity = new JLabel("Quantity");
        txtBookID = new JTextField();
        txtTitle = new JTextField();
        txtAuthor = new JTextField();
     
        txtCategory = new JTextField();
   
        txtQuantity = new JTextField();
        // Display fields are read-only
        txtTitle.setEditable(false);
        txtAuthor.setEditable(false);
      
        txtCategory.setEditable(false);
       
        txtQuantity.setEditable(false);
        btnSearch = new JButton("Search");
        btnClear = new JButton("Clear");
        btnSearch.addActionListener(this);
        btnClear.addActionListener(this);
        add(lblBookID);
        add(txtBookID);
        add(lblTitle);
        add(txtTitle);
        add(lblAuthor);
        add(txtAuthor);
 
        add(lblCategory);
        add(txtCategory);

     
        add(lblQuantity);
        add(txtQuantity);
        add(btnSearch);
        add(btnClear);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == btnSearch)
        {
            try
            {
                Connection con = DBConnection.getConnection();

                String sql =
                        "SELECT * FROM Book WHERE BookID = ?";

                PreparedStatement pst =
                        con.prepareStatement(sql);

                pst.setInt(1,
                        Integer.parseInt(txtBookID.getText()));

                ResultSet rs = pst.executeQuery();

                if(rs.next())
                {
                    txtTitle.setText(rs.getString("Title"));
                    txtAuthor.setText(rs.getString("Author"));
                   
                    txtCategory.setText(rs.getString("Category"));
               
                    txtQuantity.setText(rs.getString("Quantity"));
                }
                else
                {
                    JOptionPane.showMessageDialog(
                            this,
                            "Book not found!");
                    txtTitle.setText("");
                    txtAuthor.setText("");
             
                    txtCategory.setText("");
            
                    txtQuantity.setText("");
                }
                rs.close();
                pst.close();
                con.close();
            }
            catch(Exception ex)
            {
                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());
            }
        }
        if(e.getSource() == btnClear)
        {
            txtBookID.setText("");
            txtTitle.setText("");
            txtAuthor.setText("");
      
            txtCategory.setText("");
        
            txtQuantity.setText("");
        }
    }
}
