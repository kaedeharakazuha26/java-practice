import javax.swing.*;
import java.awt.*;

public class samp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Multi-Field Form");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(350, 200);
            frame.setLocationRelativeTo(null);

            // 3 rows, 2 columns, 10px horizontal gap, 10px vertical gap
            JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
            // Add outer padding around the form
            panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

            // Row 1: Name
            JLabel nameLabel = new JLabel("Name:");
            JTextField nameField = new JTextField();

            // Row 2: New Email Label & Text Box
            JLabel emailLabel = new JLabel("Email:");
            JTextField emailField = new JTextField();

            // Row 3: Buttons
            JButton submitButton = new JButton("Submit");
            JButton clearButton = new JButton("Clear");

            submitButton.addActionListener(e -> {
                String info = "Name: " + nameField.getText() + "\nEmail: " + emailField.getText();
                JOptionPane.showMessageDialog(frame, info);
            });

            clearButton.addActionListener(e -> {
                nameField.setText("");
                emailField.setText("");
                nameField.requestFocus();
            });

            // Components are added left-to-right, top-to-bottom
            panel.add(nameLabel);
            panel.add(nameField);
            panel.add(emailLabel);
            panel.add(emailField);
            panel.add(submitButton);
            panel.add(clearButton);

            frame.add(panel);
            frame.setVisible(true);
        });
    }
}
