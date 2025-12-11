import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Loginsystem extends JFrame {

    public Loginsystem() {
        setLayout(null);

        JLabel lb1, lb2;
        JTextField tx1;
        JButton login;
        JPasswordField tx2 = new JPasswordField();
        lb1 = new JLabel("Username");
        lb2 = new JLabel("Password");


        tx1 = new JTextField();


        login = new JButton("Login");

        lb1.setBounds(20, 20, 100, 20);
        lb2.setBounds(20, 80, 100, 20);

        tx1.setBounds(90, 20, 100, 20);
        tx2.setBounds(90, 80, 100, 20);

        login.setBounds(90, 120, 80, 30);

        add(lb1);
        add(lb2);
        add(tx1);
        add(tx2);
        add(login);

        setVisible(true);

        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        login.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String password,username;

               username = tx1.getText();
               password = new String(tx2.getPassword());

               String entryuser = "useradmin";
               String entrypassword = "12345";
                if(username.equals(entryuser) && password.equals(entrypassword)) {
                    JOptionPane.showMessageDialog(null, "You successfully login!");
                } else  {
                    JOptionPane.showMessageDialog(null,"Invalid password or username");
                }

            }
        });
        {

        }
    }

    public static void main(String[] args) {
        Loginsystem ls = new Loginsystem();
        ls.setVisible(true);


    }
}