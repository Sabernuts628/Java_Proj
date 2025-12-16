import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Temps extends JFrame {
    JLabel value,result;
    JTextField tx1, tx2, tx3, tx4;
    JButton bt,exit;
    JComboBox cb2,cb1;
     String temp [] = {"Celcius","Farenheit","Kelvin"};
    Temps() {
        setLayout(null);
        setSize(300, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        value = new JLabel("Values");

        result = new JLabel("Result");

        tx1 = new JTextField();

        tx4 = new JTextField();

        cb1 = new JComboBox(temp);
        cb2 = new JComboBox(temp);

        bt = new JButton("Compute");
        exit = new JButton("Exit");

        value.setBounds(20, 20, 100, 15);
        cb1.setBounds(120, 40, 100, 20);
        cb2.setBounds(120, 60, 100, 20);
        result.setBounds(20, 80, 100, 15);

        tx1.setBounds(120, 20, 100, 20);
        tx4.setBounds(120, 80, 100, 20);

        bt.setBounds(120, 110, 100, 30);
        exit.setBounds(120,140,100,30);

        add(value);
        add(cb1);
        add(cb2);
        add(result);
        add(tx1);

        add(tx4);
        add(bt);
         add(exit);
        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
         bt.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 double value   = Double.parseDouble(tx1.getText());
                 double result = 0;
                 //farenheit
                 if(cb1.equals("Celcius") && cb2.equals("Farenheit")) {
                     result = value*3;
                 }

             
             
                 tx4.setText(String.format("%.2f",result));
             
              }
         });
    }
        public static void main (String[]args){
            Temps mv = new Temps();
 mv.setVisible(true);
        }
    }
