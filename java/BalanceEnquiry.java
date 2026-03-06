package atm.simulation.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class BalanceEnquiry extends JFrame implements ActionListener {

    JButton back;
    String cardno;

    BalanceEnquiry(String cardno) {
        this.cardno = cardno;

        setTitle("BALANCE ENQUIRY");
        setLayout(null);

        JLabel heading = new JLabel("YOUR CURRENT BALANCE");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(170, 50, 400, 30);
        add(heading);

        JLabel balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 20));
        balanceLabel.setBounds(180, 140, 400, 30);
        add(balanceLabel);

        back = new JButton("BACK");
        back.setBounds(250, 220, 120, 40);
        back.setBackground(Color.DARK_GRAY);
        back.setForeground(Color.WHITE);
        add(back);

        back.addActionListener(this);

        int balance = 0;

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(
                    "select * from bank where card_number = '" + cardno + "'"
            );

            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        balanceLabel.setText("Rs. " + balance);

        getContentPane().setBackground(new Color(230, 230, 230));

        setSize(600, 350);
        setLocation(400, 250);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Transactions(cardno).setVisible(true);
    }
}