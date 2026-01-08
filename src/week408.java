import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class week408 {
    public static void main(String[] args) {

        JFrame win = new JFrame("คำนวณ BMI - Pakaiporn Sakunrak 68160018 n61");
        win.setBounds(100, 100, 500, 300);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel subwin = new JPanel();
        subwin.setBackground(Color.pink);

        JLabel weight = new JLabel("Weight (kg): ");
        subwin.add(weight);

        JTextField txtWeight = new JTextField(5);
        subwin.add(txtWeight);

        JLabel height = new JLabel("Height (cm): ");
        subwin.add(height);

        JTextField txtHeight = new JTextField(5);
        subwin.add(txtHeight);

        JButton b1 = new JButton("Check");
        b1.setFont(new Font("Serif", Font.PLAIN, 12));
        subwin.add(b1);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {//ถ้าไม่ถูก
                    int weight1 = Integer.parseInt(txtWeight.getText());
                    int height1 = Integer.parseInt(txtHeight.getText());

                    double height2 = height1 / 100.0;
                    double bmi = weight1 / Math.pow(height2, 2);

                    String result;
                    if (bmi < 16) {
                        result = "You are seriously underweight.";
                    } else if (bmi < 18) {
                        result = "You are underweight.";
                    } else if (bmi < 24) {
                        result = "You are normal weight.";
                    } else if (bmi < 29) {
                        result = "You are overweight.";
                    } else if (bmi < 35) {
                        result = "You are seriously overweight.";
                    } else {
                        result = "You are gravely overweight.";
                    }


                    JOptionPane.showMessageDialog(null, "BMI = " + String.format("%.2f", bmi)+"\n"+result);



                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "กรุณากรอกตัวเลขให้ถูกต้อง");
                }
            }
        });

        win.add(subwin);
        win.setVisible(true);
    }
}