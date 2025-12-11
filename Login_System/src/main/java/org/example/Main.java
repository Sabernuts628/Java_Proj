package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Toolkit;


public class Main extends JFrame {

    public Main() {
        setLayout(null);

        JLabel lab1, lab2;
        JTextField tx1;
        JButton login;
        JPasswordField tx2 = new JPasswordField();
        lab1 = new JLabel("Username");
        lab2 = new JLabel("Password");

        tx1 = new JTextField();

        login = new JButton("Login");

        lab1.setBounds(20, 20, 100, 20);
        lab2.setBounds(20, 80, 100, 20);

        tx1.setBounds(90, 20, 100, 20);
        tx2.setBounds(90, 80, 100, 20);

        login.setBounds(90, 120, 80, 30);

        add(lab1);
        add(lab2);
        add(tx1);
        add(tx2);
        add(login);

        setVisible(true);
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        login.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username;

                username = tx1.getText();
                String password = new String(tx2.getPassword());


                String entryuser = "admin";
                String entrypassword = "12345";

                try {
                    int pass = Integer.parseInt(entrypassword);

                    if (username.equals(entryuser) && password.equals(entrypassword)) {
                        Toolkit.getDefaultToolkit().beep();
                        JOptionPane.showMessageDialog(null, "Login Successfully");

                    }
                } catch (NumberFormatException exception) {
                    JOptionPane.showMessageDialog(null, "Must enter numbers only");
                }
            }
        });

    }


    public static void main(String[] args) {

        Main is = new Main();
        is.setVisible(true);

    }
}
