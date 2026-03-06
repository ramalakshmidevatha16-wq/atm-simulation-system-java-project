package atm.simulation.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener {

    JButton deposit, withdraw, fastCash, miniStatement, pinChange, balanceEnquiry, exit;
    String cardno;

    Transactions(String cardno) {
        this.cardno = cardno;

        setTitle("ATM TRANSACTIONS");
        setLayout(null);

        JLabel heading = new JLabel("PLEASE SELECT YOUR TRANSACTION");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(180, 30, 500, 30);
        add(heading);

        deposit = new JButton("DEPOSIT");
        deposit.setBounds(120, 120, 220, 40);
        add(deposit);

        fastCash = new JButton("FAST CASH");
        fastCash.setBounds(120, 180, 220, 40);
        add(fastCash);

        pinChange = new JButton("PIN CHANGE");
        pinChange.setBounds(120, 240, 220, 40);
        add(pinChange);

        withdraw = new JButton("CASH WITHDRAWAL");
        withdraw.setBounds(420, 120, 220, 40);
        add(withdraw);

        miniStatement = new JButton("MINI STATEMENT");
        miniStatement.setBounds(420, 180, 220, 40);
        add(miniStatement);

        balanceEnquiry = new JButton("BALANCE ENQUIRY");
        balanceEnquiry.setBounds(420, 240, 220, 40);
        add(balanceEnquiry);

        exit = new JButton("EXIT");
        exit.setBounds(280, 310, 200, 40);
        exit.setBackground(Color.DARK_GRAY);
        exit.setForeground(Color.WHITE);
        add(exit);

        deposit.addActionListener(this);
        withdraw.addActionListener(this);
        fastCash.addActionListener(this);
        miniStatement.addActionListener(this);
        pinChange.addActionListener(this);
        balanceEnquiry.addActionListener(this);
        exit.addActionListener(this);

        getContentPane().setBackground(new Color(230, 230, 230));

        setSize(800, 450);
        setLocation(350, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == deposit) {
            setVisible(false);
            new Deposit(cardno).setVisible(true);
        } 
        else if (ae.getSource() == withdraw) {
            setVisible(false);
            new Withdraw(cardno).setVisible(true);
        } 
        else if (ae.getSource() == balanceEnquiry) {
            setVisible(false);
            new BalanceEnquiry(cardno).setVisible(true);
        } 
        else if (ae.getSource() == fastCash) {
            JOptionPane.showMessageDialog(null, "Fast Cash - Coming Soon");
        } 
        else if (ae.getSource() == miniStatement) {
            JOptionPane.showMessageDialog(null, "Mini Statement - Coming Soon");
        } 
        else if (ae.getSource() == pinChange) {
            JOptionPane.showMessageDialog(null, "PIN Change - Coming Soon");
        } 
        else if (ae.getSource() == exit) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }
}