import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Dashboard extends JFrame implements ActionListener
{
    JLabel lblTitle;
    JButton btnAdd;
    JButton btnSearch;
    JButton btnUpdate;
    JButton btnDelete;
    JButton btnView;
    JButton btnExit;
    public Dashboard()
    {
        setTitle("Library Management System");

        setSize(500,350);

        setLayout(new BorderLayout());

        lblTitle = new JLabel(
                "LIBRARY MANAGEMENT SYSTEM",
                JLabel.CENTER);

        lblTitle.setFont(
                new Font("Arial",
                Font.BOLD,20));

        add(lblTitle, BorderLayout.NORTH);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,2,15,15));
        btnAdd = new JButton("Add Book");
        btnSearch = new JButton("Search Book");
        btnUpdate = new JButton("Update Book");
        btnDelete = new JButton("Delete Book");
        btnView = new JButton("View Books");
        btnExit = new JButton("Exit");
        btnAdd.addActionListener(this);
        btnSearch.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        btnView.addActionListener(this);
        btnExit.addActionListener(this);
        panel.add(btnAdd);
        panel.add(btnSearch);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnView);
        panel.add(btnExit);
        add(panel, BorderLayout.CENTER);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==btnAdd)
        {
            new AddBook();
        }
        else if(e.getSource()==btnSearch)
        {
            new SearchBook();
        }
        else if(e.getSource()==btnUpdate)
        {
            new UpdateBook();
        }
        else if(e.getSource()==btnDelete)
        {
            new DeleteBook();
        }
        else if(e.getSource()==btnView)
        {
            new ViewBooks();
        }
        else if(e.getSource()==btnExit)
        {
            System.exit(0);
        }
    }
}
