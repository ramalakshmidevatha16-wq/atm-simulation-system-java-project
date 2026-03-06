package atm.simulation.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener {

    JRadioButton saving, current, fixed, recurring;
    JCheckBox atm, internet, mobile, email, cheque, eStatement;
    JButton submit, cancel;
    String formno;

    SignupThree(String formno) {
        this.formno = formno;

        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 3");

        JLabel title = new JLabel("Page 3: Account Details");
        title.setFont(new Font("Raleway", Font.BOLD, 22));
        title.setBounds(250, 40, 400, 30);
        add(title);

        JLabel accType = new JLabel("Account Type:");
        accType.setBounds(100, 100, 200, 30);
        add(accType);

        saving = new JRadioButton("Saving Account");
        current = new JRadioButton("Current Account");
        fixed = new JRadioButton("Fixed Deposit Account");
        recurring = new JRadioButton("Recurring Deposit Account");

        saving.setBounds(100, 140, 200, 30);
        current.setBounds(350, 140, 200, 30);
        fixed.setBounds(100, 180, 250, 30);
        recurring.setBounds(350, 180, 300, 30);

        ButtonGroup group = new ButtonGroup();
        group.add(saving);
        group.add(current);
        group.add(fixed);
        group.add(recurring);

        add(saving);
        add(current);
        add(fixed);
        add(recurring);

        JLabel card = new JLabel("Card Number:");
        card.setBounds(100, 240, 200, 30);
        add(card);

        JLabel cardNo = new JLabel("XXXX-XXXX-XXXX-1234");
        cardNo.setBounds(300, 240, 300, 30);
        add(cardNo);

        JLabel pin = new JLabel("PIN:");
        pin.setBounds(100, 280, 200, 30);
        add(pin);

        JLabel pinNo = new JLabel("XXXX");
        pinNo.setBounds(300, 280, 200, 30);
        add(pinNo);

        JLabel services = new JLabel("Services Required:");
        services.setBounds(100, 330, 200, 30);
        add(services);

        atm = new JCheckBox("ATM Card");
        internet = new JCheckBox("Internet Banking");
        mobile = new JCheckBox("Mobile Banking");
        email = new JCheckBox("Email Alerts");
        cheque = new JCheckBox("Cheque Book");
        eStatement = new JCheckBox("E-Statement");

        atm.setBounds(100, 370, 200, 30);
        internet.setBounds(350, 370, 200, 30);
        mobile.setBounds(100, 410, 200, 30);
        email.setBounds(350, 410, 200, 30);
        cheque.setBounds(100, 450, 200, 30);
        eStatement.setBounds(350, 450, 200, 30);

        add(atm);
        add(internet);
        add(mobile);
        add(email);
        add(cheque);
        add(eStatement);

        submit = new JButton("Submit");
        submit.setBounds(250, 520, 100, 30);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(400, 520, 100, 30);
        cancel.addActionListener(this);
        add(cancel);

        setSize(850, 650);
        setLocation(350, 50);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == submit) {

            String accountType = null;
            if (saving.isSelected()) accountType = "Saving";
            else if (current.isSelected()) accountType = "Current";
            else if (fixed.isSelected()) accountType = "Fixed";
            else if (recurring.isSelected()) accountType = "Recurring";

            if (accountType == null) {
                JOptionPane.showMessageDialog(null, "Select Account Type");
                return;
            }

            // 🎲 Generate card & pin
            Random ran = new Random();
            String cardNumber = "" + (Math.abs((ran.nextLong() % 90000000L)) + 5040936000000000L);
            String pin = "" + (Math.abs((ran.nextLong() % 9000L)) + 1000L);

            String facility = "";
            if (atm.isSelected()) facility += "ATM ";
            if (internet.isSelected()) facility += "Internet ";
            if (mobile.isSelected()) facility += "Mobile ";
            if (email.isSelected()) facility += "Email ";
            if (cheque.isSelected()) facility += "Cheque ";
            if (eStatement.isSelected()) facility += "E-Statement ";

            try {
                Conn c = new Conn();
                String query = "insert into signupthree values('"
                        + formno + "','" + accountType + "','" + cardNumber + "','" + pin + "','" + facility + "')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null,
                        "Card Number: " + cardNumber + "\nPIN: " + pin);

                setVisible(false);
                new Login().setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }
}