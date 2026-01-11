import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class SwingEvents {
    static int count = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Event Operations");
        frame.setSize(300, 300);
        JPanel panel = new JPanel();

        JLabel output = new JLabel();

        JButton btn = new JButton("Click Me");
        JButton btn2 = new JButton("RESET");

        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                count = count + 1;
                System.out.println("Clicked on Button");
                // JOptionPane.showMessageDialog(btn, "Button has been clicked.", "Clicked on button", 0);
                output.setText(count + "");
            }
        });

        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                count = 0;
                output.setText(count+"");
            }

        });

        panel.add(btn);
        panel.add(btn2);
        panel.add(output);
        frame.add(panel);
        frame.setVisible(true);
    }

}
