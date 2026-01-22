import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab06_6 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("แกลเลอรีรูปภาพ");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        String[] images = {
                "D:\\onep.jpg",
                "D:\\onep2.jpg",
                "D:\\onep3.jpg",
                "D:\\onep4.jpg",
                "D:\\onep5.jpg",
        };

        for (String path : images) {

            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JLabel label = new JLabel(new ImageIcon(img));

            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    showLargeImage(path);
                }
            });

            panel.add(label);
        }

        frame.add(panel);
        frame.setVisible(true);
    }

    private static void showLargeImage(String path) {
        JFrame imgFrame = new JFrame("รูปขนาดใหญ่");
        imgFrame.setSize(850, 850);

        ImageIcon icon = new ImageIcon(path);
        Image bigImg = icon.getImage().getScaledInstance(
                800, 800, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(bigImg));

        imgFrame.add(new JScrollPane(imgLabel));
        imgFrame.setVisible(true);
    }
}
