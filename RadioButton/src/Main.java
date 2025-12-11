import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame implements ActionListener {
    JRadioButton rb1,rb2;
    JButton b;
JLabel qs;




    String questions [] = {
"What is 2+2",
"What is the capital city of philippines",
"how many continents in the world?",




};

String answers [] ={
 "8",
 "4"




        };
int i = 0;
    public Main () {
rb1 = new JRadioButton(answers[i]);
        rb2 = new JRadioButton(answers[i+1]);

        rb1.setBounds(40,40,250,30);
        rb2.setBounds(40,80,250,30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(rb1);bg.add(rb2);
        b = new JButton("Click");
        b.setBounds(100,150,80,30);
        b.addActionListener(this);
        add(rb1);add(rb2);add(b);
        setSize(300,300);
        setLayout(null); setVisible(true);
     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     setTitle("Quiz");
  qs = new JLabel(questions[i]);
  qs.setBounds(110,10,150,40);
  add(qs);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
      if (rb1.isSelected()) {
          i++;
          JOptionPane.showMessageDialog(this,"YOU FAILED FUCKING FAILED! ");

      } if (rb2.isSelected()) {
            JOptionPane.showMessageDialog(this,answers[1]);
        }
    }
 public static void main(String[] args) {
 new Main();
}
}