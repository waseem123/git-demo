import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class ItemListner {
    public static void main(String[] args) {
        JFrame f = new JFrame("ITEM LISTENER DEMO");
        f.setSize(500,500);

        JPanel panel = new JPanel();

        List l = new List();
        l.add("Solapur");
        l.add("Mumbai");
        l.add("Pune");
        l.add("Hyderabad");
        panel.add(l);
        
        JLabel lbl = new JLabel();
        panel.add(lbl);

        l.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e){
                // int index = Integer.parseInt(e.getItem().toString());
                // String itemName = l.getItem(index);
                // lbl.setText(itemName);

                String item = l.getSelectedItem();
                lbl.setText(item);
            }
        });

        f.add(panel);
        f.setVisible(true);
    }
}
