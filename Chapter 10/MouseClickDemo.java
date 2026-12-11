import javax.swing.*;
import java.awt.event.*;

public class MouseClickDemo extends JFrame {
    JLabel label;

    MouseClickDemo() {
        label = new JLabel("Click anywhere inside the window", SwingConstants.CENTER);
        add(label);

        // Attach listener to the component covering the content pane
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                label.setText("Mouse Click Detected!");
            }
        });

        setTitle("Mouse Click Event");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MouseClickDemo();
    }
}