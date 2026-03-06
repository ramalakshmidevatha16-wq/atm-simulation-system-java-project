package atm.simulation.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;

public class Withdraw extends JFrame implements ActionListener {

    JTextField amountField;
    JButton withdraw, back;
    String cardno;

    Withdraw(String cardno) {
        this.cardno = cardno;

        setTitle("CASH WITHDRAWAL");
        setLayout(null);

        JLabel heading = new JLabel("ENTER AMOUNT TO WITHDRAW");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBounds(160, 50, 400, 30);
        add(heading);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 18));
        amountLabel.setBounds(150, 130, 100, 30);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(260, 130, 200, 30);
        add(amountField);

        withdraw = new JButton("WITHDRAW");
        withdraw.setBounds(200, 200, 120, 40);
        withdraw.setBackground(Color.DARK_GRAY);
        withdraw.setForeground(Color.WHITE);
        add(withdraw);

        back = new JButton("BACK");
        back.setBounds(340, 200, 120, 40);
        back.setBackground(Color.GRAY);
        back.setForeground(Color.WHITE);
        add(back);

        withdraw.addActionListener(this);
        back.addActionListener(this);

        getContentPane().setBackground(new Color(230, 230, 230));

        setSize(600, 350);
        setLocation(400, 250);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == withdraw) {

            String amount = amountField.getText();

            if (amount.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter amount");
                return;
            }

            try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(
                        "select * from bank where card_number = '" + cardno + "'"
                );

                int balance = 0;

                while (rs.next()) {
                    if (rs.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(rs.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }

                int withdrawAmount = Integer.parseInt(amount);

                if (balance < withdrawAmount) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }

                Date date = new Date();
                String query = "insert into bank values('" + cardno + "','" + date + "','Withdraw','" + withdrawAmount + "')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs. " + withdrawAmount + " Withdrawn Successfully");

                setVisible(false);
                new Transactions(cardno).setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(cardno).setVisible(true);
        }
    }
}