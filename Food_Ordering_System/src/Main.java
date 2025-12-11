import javax.swing.*;
import java.awt.event.*;

public class Main extends JFrame implements ActionListener {
    JLabel l;
    JCheckBox cb1, cb2, cb3;
    JButton b;

    public Main() {

        l = new JLabel("Food Ordering System");
        l.setBounds(50, 50, 300, 20);


        cb1 = new JCheckBox("Pizza @ 100");
        cb1.setBounds(100, 100, 150, 20);

        cb2 = new JCheckBox("Burger @ 30");
        cb2.setBounds(100, 150, 150, 20);

        cb3 = new JCheckBox("Tea @ 10");
        cb3.setBounds(100, 200, 150, 20);

        b = new JButton("Order");
        b.setBounds(100,250,80,30);
        b.addActionListener(this);


        add(l);
        add(cb1);
        add(cb2);
        add(cb3);
        add(b);

setSize(400,400);
setLayout(null);
setVisible(true);
setDefaultCloseOperation(EXIT_ON_CLOSE);

  }



    @Override
    public void actionPerformed(ActionEvent e) {
     float amount = 0;
     StringBuilder message = new StringBuilder();
        // StringBuilder message = new StringBuilder();
     if(cb1.isSelected()) {
         amount += 100;
         message.append("Pizza: 100\n");

         if(cb2.isSelected()) {
             amount += 30;
             message.append("Burder: 30\n");

         } if (cb3.isSelected()) {
             amount += 30;
             message.append("tea: 10\n");
         }
            message.append("----------------------\n");
         message.append("Total: ").append(amount);
            JOptionPane.showMessageDialog(this,message.toString(), "Message", JOptionPane.INFORMATION_MESSAGE);
     }
    }

public static void main(String[] args) {
      new Main();
}
    }