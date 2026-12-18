import javax.swing.*;
import java.awt.*;

public class sample{
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("form");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(350, 200);
            frame.setLocationRelativeTo(null);

            
            JPanel panel = new JPanel(new GridLayout(4, 3, 10, 10));
     
            panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

          
            JLabel nameLabel = new JLabel("Name:");
            JTextField nameField = new JTextField();

            JLabel lastnameLabel = new JLabel("Lastname:");
            JTextField lastnameField = new JTextField();

            JLabel emailLabel = new JLabel("Email:");
            JTextField emailField = new JTextField();

       
            JButton submitButton = new JButton("Submit");
            JButton clearButton = new JButton("Clear");

            submitButton.addActionListener(e -> {
                String info = "Name: " + nameField.getText() +
                            "\nLastname: " + lastnameField.getText()+ "\nEmail: " + emailField.getText();

                JOptionPane.showMessageDialog(frame, info);

            });

            clearButton.addActionListener(e -> {
                nameField.setText("");
                emailField.setText("");
                nameField.requestFocus();
            });

            panel.add(nameLabel);
            panel.add(nameField);

            panel.add(lastnameLabel);
            panel.add(lastnameField);

            panel.add(emailLabel);
            panel.add(emailField);
            
            panel.add(submitButton);
            panel.add(clearButton);

            frame.add(panel);
            frame.setVisible(true);
        });
    }
}
