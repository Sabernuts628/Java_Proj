import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {
JLabel    num1,num2,sum;
JTextField tx1,tx2,tx3;
JButton bt;
    public Main () {
    setTitle("Add Caclulator");
    setLayout(null);
    setSize(300,260);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



    num1 = new JLabel("First number");
    num2 = new JLabel("Second number");
    sum = new JLabel("Total");

    tx1 = new JTextField();
    tx2 = new JTextField();
    tx3 = new JTextField();

    bt = new JButton("Sum");


// setbounds

    num1.setBounds(20,20,100,20);
    num2.setBounds(20,40,100,20);
    sum.setBounds(20,60,100,20);

  tx1.setBounds(120,20,100,20);
  tx2.setBounds(120,40,100,20);
  tx3.setBounds(120,60,100,20);


bt.setBounds(120,100,100,30);
    //add
    add(num1);add(num2);add(sum);
    add(tx1);add(tx2);add(tx3);
     add(bt);
    bt.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            double num1  = Double.parseDouble(tx1.getText());
            double num2  = Double.parseDouble(tx2.getText());
            double  num3 = num1 + num2;

            tx3.setText(String.format("%.2f", num3));

        }
    });
    }
    public static void main(String[] args) {
     Main mn = new Main();
     mn.setVisible(true);
    }
}