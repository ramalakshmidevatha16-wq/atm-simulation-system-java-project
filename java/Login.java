package atm.simulation.system;

import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

          
public class Login extends JFrame implements ActionListener {
    JButton login,signup,clear;
    JTextField cardTextField;
    JPasswordField pinTextField;

    Login(){
        setTitle("AUTOMATED TELLER MACHINE");
        
        setLayout(null);
        
        
       
        ImageIcon i1 = new ImageIcon(
    Login.class.getResource("logo.jfif")
);
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label= new JLabel(i3);
        label.setBounds(70,10,100,100);
        add(label);
        
        
        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Oswald",Font.BOLD,38));
        text.setBounds(200,40,600,60);
        add(text);
        
        JLabel cardno = new JLabel("Card No:");
        cardno.setFont(new Font("Arial",Font.BOLD,28));
        cardno.setBounds(120,150,150,30);
        add(cardno);
        
        cardTextField = new JTextField();
        cardTextField.setBounds(300,150,230,30);
        cardTextField.setFont(new Font("Arial",Font.BOLD,14));
        
        add(cardTextField);
        
        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Arial",Font.BOLD,28));
        pin.setBounds(120,220,150,30);
        add(pin);
        
        pinTextField = new JPasswordField();
        pinTextField.setBounds(300,220,230,30);
        pinTextField.setFont(new Font("Arial",Font.BOLD,14));
        add(pinTextField);
        
       
        login= new JButton("SIGN IN");
        login.setBounds(300,300,100,30);
        login.setBackground(Color.DARK_GRAY);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        
        
        clear= new JButton("CLEAR");
        clear.setBounds(430,300,100,30);
        clear.setBackground(Color.DARK_GRAY);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);
        
        signup= new JButton("SIGN UP");
        signup.setBounds(300,350,230,30);
        signup.setBackground(Color.DARK_GRAY);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);
      
        getContentPane().setBackground(Color.LIGHT_GRAY);
        
        setSize(800, 480);
        setVisible(true);
        setLocation(350, 200);
    }
    public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource() == clear)
        { 
            cardTextField.setText("");
            pinTextField.setText("");
        }else if (ae.getSource() == login) {

    String cardno = cardTextField.getText();
    String pin = new String(pinTextField.getPassword());

    try {
        Conn c = new Conn();
        String query = "select * from signupthree where card_number = '" + cardno + "' and pin = '" + pin + "'";
        ResultSet rs = c.s.executeQuery(query);

        if (rs.next()) {
    setVisible(false);                 
    new Transactions(cardno).setVisible(true);   
} else {
    JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
}

    } catch (Exception e) {
        e.printStackTrace();
    }
}

        else if(ae.getSource()==signup)
        {
            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }
    
    public static void main(String args[]) {
        new Login();
    }
}