import javax.swing.*;

public class Tables {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Working with JTables");
        frame.setSize(500,500);
        frame.setVisible(true);

        JPanel panel = new JPanel();
        frame.add(panel);

        String[] headers = {"ROLL NO","NAME","CITY"};
        String[][] data = {
            {"101","Junead","Solapur"},
            {"102","Maaz","Pune"},
            {"103","Javeriya","Mumai"},
            {"104","Aniket","Solapur"}
        };

        JTable table = new JTable(data,headers);
        panel.add(table);
        
    }
}
