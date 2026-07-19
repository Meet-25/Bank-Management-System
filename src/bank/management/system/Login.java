package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JLabel lable1, lable2, lable3;
    JTextField textField;
    JPasswordField passwordField;
    JButton signIn, logiIn, Clear;

    Login() {
        super("Banking");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350, 10, 100, 100);
        add(image);

        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2 = ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel image2 = new JLabel(ii3);
        image2.setBounds(650, 350, 100, 100);
        add(image2);

        lable1 = new JLabel("Willkommen Sie");
        lable1.setBounds(265, 135, 450, 40);
        lable1.setForeground(Color.white);
        lable1.setFont(new Font("avanti", Font.BOLD, 38));
        add(lable1);

        lable2 = new JLabel("Card No: ");
        lable2.setBounds(150, 190, 375, 30);
        lable2.setForeground(Color.white);
        lable2.setFont(new Font("avanti", Font.BOLD, 38));
        add(lable2);

        textField = new JTextField(15);
        textField.setBounds(350, 190, 230, 30);
        textField.setFont(new Font("Arial", Font.BOLD, 19));
        add(textField);

        lable3 = new JLabel("Pin no: ");
        lable3.setBounds(150, 250, 375, 30);
        lable3.setForeground(Color.white);
        lable3.setFont(new Font("avanti", Font.BOLD, 38));
        add(lable3);

        passwordField = new JPasswordField();
        passwordField.setBounds(350, 250, 230, 30);
        passwordField.setFont(new Font("Arial", Font.BOLD, 14));
        add(passwordField);

        signIn = new JButton("SIGN IN");
        signIn.setForeground(Color.white);
        signIn.setBackground(Color.BLACK);
        signIn.setFont(new Font("Arial", Font.BOLD, 14));
        signIn.setBounds(300, 300, 100, 30);
        signIn.addActionListener(this);
        add(signIn);

        Clear = new JButton("CLEAR");
        signIn.setForeground(Color.white);
        signIn.setBackground(Color.BLACK);
        Clear.setFont(new Font("Arial", Font.BOLD, 14));
        Clear.setBounds(430, 300, 100, 30);
        Clear.addActionListener(this);
        add(Clear);

        logiIn = new JButton("LOG IN");
        logiIn.setForeground(Color.BLACK);
        logiIn.setBackground(Color.YELLOW);
        logiIn.setFont(new Font("Arial", Font.BOLD, 14));
        logiIn.setBounds(300, 350, 230, 30);
        logiIn.addActionListener(this);
        add(logiIn);

        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2 = iii1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel image3 = new JLabel(iii3);
        image3.setBounds(0, 0, 850, 480);
        add(image3);

        setLayout(null);
        setSize(850, 480);
        setLocation(450, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            if (e.getSource() == signIn) {
                new SignUp();
                setVisible(false);
            } else if (e.getSource() == Clear) {
                textField.setText("");
                passwordField.setText("");
            } else if (e.getSource() == logiIn) {
                Connn connn = new Connn();
                String cardNO = textField.getText();
                String pin = passwordField.getText();
                String q = "select * from login where card_number = '"+cardNO+"' and  pin = '"+pin+"'";
                ResultSet resultset = connn.statement.executeQuery(q);
                if (resultset.next()) {
                    setVisible(false);
                    new main_Class(pin);
                }
                else{
                    JOptionPane.showMessageDialog(null,"incorrect card no or pin.");
                }
            }
        } catch (Exception E) {
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Login();
    }


}
