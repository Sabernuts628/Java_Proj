import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Bmical extends JFrame {
    JLabel lb1, lb2, lb3, lb4;
    JTextField tx1, tx2, tx3, tx4;
    JButton compute;

    Bmical() {
        // Initialize components
        lb1 = new JLabel("Kilogram(mass)");
        lb2 = new JLabel("Meters(Height)");
        lb3 = new JLabel("BMI result");
        lb4 = new JLabel("Remarks");

        tx1 = new JTextField();
        tx2 = new JTextField();
        tx3 = new JTextField();
        tx4 = new JTextField();

        compute = new JButton("Compute");

        // Set the layout
        setSize(420, 550);
        setLayout(null);

        // Set bounds for labels and text fields
        lb1.setBounds(20, 20, 120, 15);
        tx1.setBounds(20, 40, 100, 20);

        lb2.setBounds(20, 80, 120, 15);
        tx2.setBounds(20, 100, 100, 20);

        lb3.setBounds(20, 140, 120, 15);
        tx3.setBounds(20, 160, 100, 20);

        lb4.setBounds(20, 200, 120, 15);
        tx4.setBounds(20, 220, 100, 20);

        compute.setBounds(20, 260, 100, 30);

        // Add components to the frame
        add(lb1);
        add(tx1);
        add(lb2);
        add(tx2);
        add(lb3);
        add(tx3);
        add(lb4);
        add(tx4);
        add(compute);

        // Frame settings
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          compute.addActionListener(new ActionListener() {
              @Override
              public void actionPerformed(ActionEvent e) {
                  double kg = Double.parseDouble(tx1.getText());
                  double height = Double.parseDouble(tx2.getText());
                  double result = kg / (height * height);

                  tx3.setText(String.format("%.2f", result));

                  String remarks = "";
                  if (result < 18.5) {
                      remarks = "Underweight";
                  } else if (result < 24.9) {
                      remarks = "Normal weight";
                  } else if (result < 30) {
                      remarks = "Overweight";
                  } else {
                      remarks = "Obese";
                  }
                  tx4.setText(remarks);
               JOptionPane.showMessageDialog(null,remarks);

              }
          });
    }

    public static void main(String[] args) {
        Bmical cal = new Bmical();
        cal.setVisible(true);
    }
}
