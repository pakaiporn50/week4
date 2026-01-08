import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class week401 {
    public static void main(String[] args){
        JFrame f = new JFrame();
        f.setTitle("Hello Pakaiporn Sakunrak 68160018 n61");
        f.setSize(500,300);
        f.setLayout(new FlowLayout());


        //ป้อนชื่อ
        JLabel name = new JLabel();
        name.setText("Enter name: ");
        f.add(name);
        JTextField namebox = new JTextField(5);
        f.add(namebox);
        JButton b1 = new JButton();
        b1.setText("Send");
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = namebox.getText();
                JOptionPane.showMessageDialog(null,"Hello "+name);
            }
        });
        f.add(b1);
        f.setVisible(true);

    }

}
