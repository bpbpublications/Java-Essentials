import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class DeleteBook extends JFrame implements ActionListener
{
    JLabel lblBookID, lblTitle, lblAuthor, 
            lblCategory,  lblQuantity;
    JTextField txtBookID, txtTitle, txtAuthor,
             txtCategory,
             txtQuantity;
    JButton btnSearch, btnDelete, btnClear;
    public DeleteBook()
    {
        setTitle("Delete Book");
        setSize(550,420);
        setLayout(new GridLayout(6,2,10,10));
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

        txtTitle.setEditable(false);
        txtAuthor.setEditable(false);
        
        txtCategory.setEditable(false);
        
        txtQuantity.setEditable(false);
        btnSearch = new JButton("Search");
        btnDelete = new JButton("Delete Book");
        btnClear = new JButton("Clear");
        btnSearch.addActionListener(this);
        btnDelete.addActionListener(this);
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
        add(btnDelete);
        add(new JLabel(""));
        add(btnClear);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==btnSearch)
        {
            try
            {
                Connection con=DBConnection.getConnection();
                PreparedStatement pst=
                        con.prepareStatement(
                        "SELECT * FROM Book WHERE BookID=?");
                pst.setInt(1,
                        Integer.parseInt(txtBookID.getText()));
                ResultSet rs=pst.executeQuery();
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
        if(e.getSource()==btnDelete)
        {
            try
            {
                int option = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this book?",
                        "Confirm Deletion",
                        JOptionPane.YES_NO_OPTION);

                if(option==JOptionPane.YES_OPTION)
                {
                    Connection con=DBConnection.getConnection();

                    PreparedStatement pst=
                            con.prepareStatement(
                            "DELETE FROM Book WHERE BookID=?");

                    pst.setInt(1,
                            Integer.parseInt(txtBookID.getText()));

                    int rows=pst.executeUpdate();
                    if(rows>0)
                    {
                        JOptionPane.showMessageDialog(
                                this,
                                "Book deleted successfully!");
                        txtBookID.setText("");
                        txtTitle.setText("");
                        txtAuthor.setText("");
                      
                        txtCategory.setText("");
                  
                        txtQuantity.setText("");
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(
                                this,
                                "Book not found!");
                    }
                    pst.close();
                    con.close();
                }
            }
            catch(Exception ex)
            {
                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());
            }
        }
        if(e.getSource()==btnClear)
        {
            txtBookID.setText("");
            txtTitle.setText("");
            txtAuthor.setText("");
      
            txtCategory.setText("");
       
            txtQuantity.setText("");
        }
    }
}
