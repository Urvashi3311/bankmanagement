package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JLabel label1,label2,label3;
    JTextField textField2;
    JPasswordField passwordField3;

    JButton buttton1,buttton2,buttton3;
    Login(){//constructor
        super("Bank Mangement System");
       ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(350,10,100,100);
        add(image);

        ImageIcon ii1=new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2=ii1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon ii3=new ImageIcon(ii2);
        JLabel iimage=new JLabel(ii3);
        iimage.setBounds(630,350,100,100);
        add(iimage);

        label1=new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("AvantGarde",Font.BOLD,38));
        label1.setBounds(230,125,450,40);
        add(label1);

        label2=new JLabel("Card No:");
        label2.setFont(new Font("Railway",Font.BOLD,20));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150,190,375,30);
        add(label2);

        textField2=new JTextField(15);
        textField2.setBounds(325,190,230,30);
        textField2.setFont(new Font("Arial",Font.BOLD,14));
        add(textField2);

        label3=new JLabel("PIN: ");
        label3.setFont(new Font("Railway",Font.BOLD,20));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150,250,375,30);
        add(label3);

        passwordField3=new JPasswordField(15);
        passwordField3.setBounds(325,250,230,30);
        passwordField3.setFont(new Font("Arial",Font.BOLD,14));
        add(passwordField3);

        buttton1=new JButton("SIGN IN");
        buttton1.setFont(new Font("Arial",Font.BOLD,14));
        buttton1.setForeground(Color.WHITE);
        buttton1.setBackground(Color.BLACK);
        buttton1.setBounds(300,300,100,30);
        buttton1.addActionListener(this);
        add(buttton1);

        buttton2=new JButton("CLEAR");
        buttton2.setFont(new Font("Arial",Font.BOLD,14));
        buttton2.setForeground(Color.WHITE);
        buttton2.setBackground(Color.BLACK);
        buttton2.setBounds(430,300,100,30);
        buttton2.addActionListener(this);
        add(buttton2);

        buttton3=new JButton("SIGN UP");
        buttton3.setFont(new Font("Arial",Font.BOLD,14));
        buttton3.setForeground(Color.WHITE);
        buttton3.setBackground(Color.BLACK);
        buttton3.setBounds(300,350,230,30);
        buttton3.addActionListener(this);
        add(buttton3);

        ImageIcon iii1=new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2=iii1.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon iii3=new ImageIcon(iii2);
        JLabel iiimage=new JLabel(iii3);
        iiimage.setBounds(0,0,850,480);
        add(iiimage);

        setLayout(null);
       setSize(850,480);
       setLocation(300,100);
       setUndecorated(true);
       setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       try{
          if(e.getSource()==buttton1){
              Con c=new Con();
              String cardno=textField2.getText();
              String pin=passwordField3.getText();
              String q="select * from login where card_number= '"+cardno+"' and pin='"+pin+"'";
              ResultSet resultSet=c.statement.executeQuery(q);
              if(resultSet.next()){
                  setVisible(false);
                  new main_Class(pin);
              }
              else {
                  JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
              }


          } else if (e.getSource()==buttton2) {
              textField2.setText("");
              passwordField3.setText("");
          }
          else if(e.getSource()==buttton3){
              new Signup();
              setVisible(false);
          }
       }
       catch (Exception E){
           E.printStackTrace();
        }
    }

    public static void main(String[] args) {
      new Login();//object
    }
}
