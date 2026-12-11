import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class AddBook extends JFrame implements ActionListener
{
    JLabel lblTitle, lblAuthor, 
           lblCategory,  lblQuantity;
    JTextField txtTitle, txtAuthor, 
               txtCategory,  txtQuantity;
    JButton btnAdd, btnClear;
    public AddBook()
    {
        setTitle("Add Book");
        setSize(500, 400);
        setLayout(new GridLayout(8,2,10,10));
        lblTitle = new JLabel("Book Title");
        lblAuthor = new JLabel("Author");
       
        lblCategory = new JLabel("Category");
        
        lblQuantity = new JLabel("Quantity");
        txtTitle = new JTextField();
        txtAuthor = new JTextField();
        
        txtCategory = new JTextField();
       
        txtQuantity = new JTextField();
        btnAdd = new JButton("Add Book");
        btnClear = new JButton("Clear");
        btnAdd.addActionListener(this);
        btnClear.addActionListener(this);
        add(lblTitle);
        add(txtTitle);
        add(lblAuthor);
        add(txtAuthor);
      
        add(lblCategory);
        add(txtCategory);
       
        add(lblQuantity);
        add(txtQuantity);
        add(btnAdd);
        add(btnClear);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == btnAdd)
        {
            try
            {
                Connection con =
                        DBConnection.getConnection();
                String sql =
                        "INSERT INTO Book "
                      + "(Title,Author,"
                      + "Category,Quantity)"
                      + " VALUES (?,?,?,?)";
                PreparedStatement pst =
                        con.prepareStatement(sql);
                pst.setString(1, txtTitle.getText());
                pst.setString(2, txtAuthor.getText());
            
                pst.setString(3, txtCategory.getText());
                
                pst.setInt(4,
                        Integer.parseInt(
                                txtQuantity.getText()));
                pst.executeUpdate();
                JOptionPane.showMessageDialog(
                        this,
                        "Book Added Successfully!");
                txtTitle.setText("");
                txtAuthor.setText("");
               
                txtCategory.setText("");
               
                txtQuantity.setText("");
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
            txtTitle.setText("");
            txtAuthor.setText("");
          
            txtCategory.setText("");
    
            txtQuantity.setText("");
        }
    }
}   
