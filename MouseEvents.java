import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MouseEvents {
    public static void main(String[] args) {
        JFrame f = new JFrame("MOUSE EVENTS");
        f.setSize(500, 500);
        f.setVisible(true);

        JPanel panel = new JPanel();
        f.add(panel);

        JLabel output = new JLabel();
        panel.add(output);

        panel.addMouseListener(new MouseListener() {
            public void mousePressed(MouseEvent e) {
                output.setText("MOUSE PRESSED");
            }

            public void mouseReleased(MouseEvent e) {
                output.setText("MOUSE RELEASED");
            }

            public void mouseEntered(MouseEvent e) {
                output.setText("MOUSE ENTERED");
            }

            public void mouseExited(MouseEvent e) {
                output.setText("MOUSE EXITED");
            }

            
            public void mouseClicked(MouseEvent e) {
                // output.setText("MOUSE CLICKED");
            }
        });

    }
}
