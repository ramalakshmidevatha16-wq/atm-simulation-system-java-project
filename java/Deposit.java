package atm.simulation.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    JTextField amount;
    JButton deposit, back;
    String cardno;

    Deposit(String cardno) {

        this.cardno = cardno;

        setLayout(null);

        JLabel text = new JLabel("Enter the amount you want to Deposit");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(180, 150, 400, 30);
        add(text);

        amount = new JTextField();
        amount.setBounds(180, 200, 320, 30);
        add(amount);

        deposit = new JButton("DEPOSIT");
        deposit.setBounds(180, 250, 150, 30);
        deposit.addActionListener(this);
        add(deposit);

        back = new JButton("BACK");
        back.setBounds(350, 250, 150, 30);
        back.addActionListener(this);
        add(back);

        setSize(700, 500);
        setLocation(350, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == deposit) {

            String amt = amount.getText();
            Date date = new Date();

            if (amt.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter amount");
            } else {
                try {
                    Conn c = new Conn();
                    String query = "insert into bank values('" + cardno + "','" + date + "','Deposit','" + amt + "')";
                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Rs " + amt + " Deposited Successfully");

                    setVisible(false);
                    new Transactions(cardno).setVisible(true);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(cardno).setVisible(true);
        }
    }
}