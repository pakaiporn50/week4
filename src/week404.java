import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class week404 {
    public static void main(String[] args) {
        // หน้าต่าง
        // หมายเหตุ: ตรงชื่อ title ในรูปพิมพ์ว่า "Gradeing" (เกินตัว e มา) 
        // แต่ผมพิมพ์ตามรูปให้นะครับ ถ้าจะแก้ให้ถูกคือ "Grading"
        JFrame f = new JFrame("Gradeing Program: Pakaiporn Sakunrak 68160018 n61");
        f.setSize(500, 300);
        f.setLayout(new FlowLayout());

        // คะแนนตัวที่ 1 (Midterm)
        JTextField midbox = new JTextField(5);
        // คะแนนตัวที่ 2 (Final)
        JTextField finbox = new JTextField(5);
        // คะแนนตัวที่ 3 (Homework)
        JTextField hwbox = new JTextField(5);

        JButton b1 = new JButton("Grade");
        JLabel label1 = new JLabel();

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // รับค่าจาก TextFields
                // หมายเหตุ: .getText() ได้ค่าเป็น String อยู่แล้ว ไม่จำเป็นต้อง .toString() ต่อท้ายก็ได้ครับ 
                // แต่ผมใส่ไว้ตามรูปเพื่อให้เหมือนต้นฉบับครับ
                String strmid = midbox.getText().toString();
                String strfin = finbox.getText().toString();
                String strhw = hwbox.getText().toString(); // ในรูปตัวแปรนี้หายไปนิดหน่อย แต่เดาว่าเป็น strhw

                // แปลง String เป็นตัวเลข (double)
                double mid = Double.parseDouble(strmid);
                double fin = Double.parseDouble(strfin);
                double hw = Double.parseDouble(strhw); // บรรทัดนี้ในรูปที่ 1 มีการประกาศตัวแปร double hw

                double total = mid + fin + hw;
                char grade;

                // ตรวจสอบเงื่อนไขเกรด
                if (total >= 80)
                    grade = 'A';
                else if (total >= 70)
                    grade = 'B';
                else if (total >= 60)
                    grade = 'C';
                else if (total >= 50)
                    grade = 'D';
                else
                    grade = 'F';

                // แสดงผลลัพธ์
                label1.setText("" + grade);
            }
        });

        // เพิ่ม Component ลงใน Frame
        f.add(midbox);
        f.add(finbox);
        f.add(hwbox);
        f.add(b1);
        f.add(label1);

        f.setVisible(true);
    }
}