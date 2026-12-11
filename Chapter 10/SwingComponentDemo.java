import javax.swing.*;
import java.awt.*;

public class SwingComponentDemo {
    public static void main(String[] args) {
        // 1. JFrame (The Main Window Container)
        JFrame frame = new JFrame("Java Swing Component Guide (JFrame)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(550, 450);
        frame.setLocationRelativeTo(null); // Center on screen
        
        // Use a structured layout with padding
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 2. JLabel
        JLabel label = new JLabel("1. This is a JLabel");
        panel.add(label);

        // 3. JTextField
        JTextField textField = new JTextField("2. JTextField (Editable Single-Line Text)");
        panel.add(textField);

        // 4. JPasswordField
        JPasswordField passwordField = new JPasswordField("Password123");
        // Note: It will show dots, perfectly demonstrating JPasswordField behavior
        panel.add(passwordField);

        // 5. JCheckBox
        JCheckBox checkBox = new JCheckBox("3. JCheckBox (Selectable Options)", true);
        panel.add(checkBox);

        // 6. JRadioButton
        JRadioButton radioButton = new JRadioButton("4. JRadioButton (Single Choice Option)", true);
        panel.add(radioButton);

        // 7. JComboBox
        String[] items = { "5. JComboBox (Dropdown Item 1)", "Item 2", "Item 3" };
        JComboBox<String> comboBox = new JComboBox<>(items);
        panel.add(comboBox);

        // 8. JTextArea
        JTextArea textArea = new JTextArea("6. JTextArea\nMulti-line text container area.");
        textArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        panel.add(textArea);

        // 9. JButton
        JButton button = new JButton("7. JButton (Click Action Trigger)");
        panel.add(button);

        frame.add(panel);
        
        // Make the frame visible first
        frame.setVisible(true);

        // 10. JOptionPane (Triggers an overlay alert dialog immediately)
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(frame, 
                "8. This dialog box is a JOptionPane.", 
                "JOptionPane Notice", 
                JOptionPane.INFORMATION_MESSAGE);
        });
    }
}