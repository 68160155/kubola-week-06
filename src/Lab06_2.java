import javax.swing.*;
import java.awt.*;

public class Lab06_2 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("แสดงรูปภาพบน JLabel");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon icon = new ImageIcon("D:\\onep.jpg");

        Image img = icon.getImage().getScaledInstance(350, 380, Image.SCALE_SMOOTH);

        JLabel label = new JLabel(new ImageIcon(img));
        label.setHorizontalAlignment(JLabel.CENTER);

        frame.add(label);

        frame.setVisible(true);
    }
}

