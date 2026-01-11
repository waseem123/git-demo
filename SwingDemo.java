import javax.swing.*;
import java.awt.Font;

class SwingDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("My Swing Window");
        f.setSize(500, 300);
        f.setVisible(true);

        JPanel panel = new JPanel();

        JLabel nameLabel = new JLabel("FULL NAME", SwingConstants.LEFT);
        Font currentFont = nameLabel.getFont();
        Font ft = new Font(currentFont.getFontName(), currentFont.getStyle(), 24);
        nameLabel.setFont(ft);
        JTextField nameField = new JTextField(20);
        JButton btn = new JButton("Save");

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(btn);

        f.add(panel);
    }
}