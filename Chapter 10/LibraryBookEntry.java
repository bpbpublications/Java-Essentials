import javax.swing.*;

public class LibraryBookEntry {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Library Book Entry Form");

        JLabel lblBookId = new JLabel("Book ID:");
        JLabel lblTitle = new JLabel("Book Title:");
        JLabel lblAuthor = new JLabel("Author Name:");
        JLabel lblDescription = new JLabel("Description:");

        JTextField txtBookId = new JTextField();
        JTextField txtTitle = new JTextField();
        JTextField txtAuthor = new JTextField();

        JTextArea txtDescription = new JTextArea();

        JButton btnSave = new JButton("Save");
        JButton btnClear = new JButton("Clear");

        lblBookId.setBounds(30,30,100,25);
        txtBookId.setBounds(140,30,200,25);

        lblTitle.setBounds(30,70,100,25);
        txtTitle.setBounds(140,70,200,25);

        lblAuthor.setBounds(30,110,100,25);
        txtAuthor.setBounds(140,110,200,25);

        lblDescription.setBounds(30,150,100,25);
        txtDescription.setBounds(140,150,200,80);

        btnSave.setBounds(90,260,100,30);
        btnClear.setBounds(210,260,100,30);

        frame.add(lblBookId);
        frame.add(txtBookId);

        frame.add(lblTitle);
        frame.add(txtTitle);

        frame.add(lblAuthor);
        frame.add(txtAuthor);

        frame.add(lblDescription);
        frame.add(txtDescription);

        frame.add(btnSave);
        frame.add(btnClear);

        frame.setLayout(null);
        frame.setSize(420,360);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}