import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {
JLabel height, weight,lb3,lb4;
JTextField tx1,tx2,tx3,tx4;
JButton  bt;

  public Main () {
    setLayout(null);
    setSize(300,280);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    height = new JLabel("Height(Meters)");
    weight = new JLabel("Weight(kg)");
    lb3 = new JLabel("Status");
    lb4 = new JLabel("BMI");

    tx1 = new JTextField();
    tx2 = new JTextField();
    tx3 = new JTextField();
    tx4 = new JTextField();

    bt = new JButton("Compute");

   height.setBounds(20,20,100,15);
   weight.setBounds(20,40,100,15);
   lb3.setBounds(20,60,100,15);
   lb4.setBounds(20,80,100,15);

    tx1.setBounds(120,20,100,20);
    tx2.setBounds(120,40,100,20);
    tx3.setBounds(120,60,100,20);
    tx4.setBounds(120,80,100,20);

    bt.setBounds(120,110,100,30);


    add(height);add(weight);add(lb3); add(lb4);
    add(tx1); add(tx2); add(tx3);add(tx4);
   add(bt);

     bt.addActionListener(new ActionListener() {
       @Override
       public void actionPerformed(ActionEvent e) {
         double wg = Double.parseDouble(tx1.getText());
         double ht = Double.parseDouble(tx2.getText());
        double bmi = ht/(wg * wg);
           String status = "";

           if (bmi < 18.4) {
             status = "Under Weight";
           } else if (bmi < 25) {
             status = "Normal Weight";
           } else if (bmi < 30.99) {
             status = "Over Weight";
           } else if (bmi >= 30) {
             status = "Obesity";
           }
          tx3.setText(status);
           tx4.setText(String.format("%.2f",bmi));
       }
     });

  }

    public static void main(String[] args) {
          Main main  = new Main();
          main.setVisible(true);
    }
}