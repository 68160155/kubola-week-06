import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab06_7 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("ปุ่มรูปภาพ");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        String[] images = {
                "D:\\onep.jpg",
                "D:\\onep2.jpg",
                "D:\\onep3.jpg",
        };

        for (String path : images) {

            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JButton button = new JButton(new ImageIcon(img));

            button.setBorder(null);
            button.setContentAreaFilled(false);

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showLargeImage(path);
                }
            });

            panel.add(button);
        }


        frame.add(panel);
        frame.setVisible(true);
    }

    private static void showLargeImage(String path) {

        JFrame imgFrame = new JFrame("รูปขนาดใหญ่");
        imgFrame.setSize(500, 500);

        ImageIcon icon = new ImageIcon(path);
        JLabel label = new JLabel(icon);
        
        imgFrame.add(new JScrollPane(label));
        imgFrame.setVisible(true);
    }
}
