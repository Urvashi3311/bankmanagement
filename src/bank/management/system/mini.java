package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class mini extends JFrame implements ActionListener {
    String pin;
    JButton button;

    mini(String pin) {
        this.pin = pin;
        getContentPane().setBackground(new Color(255, 204, 204));
        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);

        // Transaction details area (multi-line)
        JLabel label1 = new JLabel();
        label1.setBounds(20, 140, 360, 200);
        label1.setFont(new Font("Courier New", Font.PLAIN, 12)); // monospaced font
        add(label1);

        JLabel label2 = new JLabel("India Bank");
        label2.setFont(new Font("System", Font.BOLD, 15));
        label2.setBounds(150, 20, 200, 20);
        add(label2);

        JLabel label3 = new JLabel();
        label3.setBounds(20, 80, 300, 20);
        add(label3);

        JLabel label4 = new JLabel();
        label4.setBounds(20, 400, 300, 20);
        add(label4);

        // Fetch and display card number
        try {
            Con c = new Con();
            ResultSet resultSet = c.statement.executeQuery("select * from login where pin = '" + pin + "'");
            while (resultSet.next()) {
                String cardNumber = resultSet.getString("card_number");
                label3.setText("Card Number: " +
                        cardNumber.substring(0, 4) + "XXXXXXXX" +
                        cardNumber.substring(cardNumber.length() - 4));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Fetch and display transactions
        try {
            int balance = 0;
            Con c = new Con();
            ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");

            StringBuilder statementText = new StringBuilder("<html><pre>");

            while (resultSet.next()) {
                String date = resultSet.getString("date");
                String type = resultSet.getString("type");
                String amount = resultSet.getString("amount");

                // Format neatly with fixed column widths
                statementText.append(String.format("%-15s %-10s %10s", date, type, amount))
                        .append("\n");

                if (type.equals("Deposit")) {
                    balance += Integer.parseInt(amount);
                } else {
                    balance -= Integer.parseInt(amount);
                }
            }

            statementText.append("</pre></html>");
            label1.setText(statementText.toString());
            label4.setText("Your Total Balance is Rs " + balance);

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Exit button
        button = new JButton("Exit");
        button.setBounds(20, 500, 100, 25);
        button.addActionListener(this);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        add(button);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new mini("");  // test with a pin
    }
}
