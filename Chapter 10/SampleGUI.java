import javax.swing.*;

public class SampleGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Registration Form");

        JLabel lblName = new JLabel("Name:");
        JLabel lblPassword = new JLabel("Password:");
        JLabel lblGender = new JLabel("Gender:");
        JLabel lblCourse = new JLabel("Course:");
        JLabel lblAddress = new JLabel("Address:");

        JTextField txtName = new JTextField();
        JPasswordField txtPassword = new JPasswordField();

        JRadioButton rbMale = new JRadioButton("Male");
        JRadioButton rbFemale = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);

        String courses[] = {"BCA", "B.Tech", "MCA", "M.Tech"};
        JComboBox<String> cmbCourse = new JComboBox<>(courses);

        JTextArea txtAddress = new JTextArea();

        JCheckBox chkTerms = new JCheckBox("I accept Terms & Conditions");

        JButton btnSubmit = new JButton("Submit");
        JButton btnReset = new JButton("Reset");

        lblName.setBounds(30,20,100,25);
        txtName.setBounds(140,20,180,25);

        lblPassword.setBounds(30,60,100,25);
        txtPassword.setBounds(140,60,180,25);

        lblGender.setBounds(30,100,100,25);
        rbMale.setBounds(140,100,70,25);
        rbFemale.setBounds(220,100,80,25);

        lblCourse.setBounds(30,140,100,25);
        cmbCourse.setBounds(140,140,180,25);

        lblAddress.setBounds(30,180,100,25);
        txtAddress.setBounds(140,180,180,60);

        chkTerms.setBounds(30,255,220,25);

        btnSubmit.setBounds(70,295,100,30);
        btnReset.setBounds(190,295,100,30);

        frame.add(lblName);
        frame.add(txtName);

        frame.add(lblPassword);
        frame.add(txtPassword);

        frame.add(lblGender);
        frame.add(rbMale);
        frame.add(rbFemale);

        frame.add(lblCourse);
        frame.add(cmbCourse);

        frame.add(lblAddress);
        frame.add(txtAddress);

        frame.add(chkTerms);

        frame.add(btnSubmit);
        frame.add(btnReset);

        frame.setLayout(null);
        frame.setSize(400,400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}