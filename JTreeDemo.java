import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
public class JTreeDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Working with JTables");
        frame.setSize(500,500);
        frame.setVisible(true);

        JPanel panel = new JPanel();
        frame.add(panel);

        DefaultMutableTreeNode rootNode = new DefaultMutableTreeNode("GrandParent");
        DefaultMutableTreeNode parentNode1 = new DefaultMutableTreeNode("Father");
        DefaultMutableTreeNode parentNode2 = new DefaultMutableTreeNode("Uncle");
        DefaultMutableTreeNode childNode1 = new DefaultMutableTreeNode("Brother");
        DefaultMutableTreeNode childNode2 = new DefaultMutableTreeNode("Cousin1");
        DefaultMutableTreeNode childNode3 = new DefaultMutableTreeNode("Cousin2");
        DefaultMutableTreeNode grandchildNode = new DefaultMutableTreeNode("Niece");

        rootNode.add(parentNode1);
        rootNode.add(parentNode2);

        parentNode1.add(childNode1);
        parentNode2.add(childNode2);
        parentNode2.add(childNode3);
        childNode2.add(grandchildNode);

        JTree tree = new JTree(rootNode);
        panel.add(tree);
        

    }
}
