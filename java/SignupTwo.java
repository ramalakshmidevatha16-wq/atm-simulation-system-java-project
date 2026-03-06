package atm.simulation.system;

import atm.simulation.system.Conn;
import atm.simulation.system.SignupThree;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener {

    JTextField panTextField, aadharTextField;
    JRadioButton seniorYes, seniorNo, accYes, accNo;
    JComboBox religionBox, categoryBox, incomeBox, educationBox, occupationBox;
    JButton next;
    String formno;

    SignupTwo(String formno) {
        this.formno = formno;

        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        JLabel title = new JLabel("Page 2: Additional Details");
        title.setFont(new Font("Raleway", Font.BOLD, 22));
        title.setBounds(250, 40, 400, 30);
        add(title);

        JLabel religion = new JLabel("Religion:");
        religion.setBounds(100, 100, 150, 30);
        add(religion);

        String[] religions = {"Hindu", "Muslim", "Christian", "Sikh", "Other"};
        religionBox = new JComboBox(religions);
        religionBox.setBounds(300, 100, 400, 30);
        add(religionBox);

        JLabel category = new JLabel("Category:");
        category.setBounds(100, 150, 150, 30);
        add(category);

        String[] categories = {"General", "OBC", "SC", "ST", "Other"};
        categoryBox = new JComboBox(categories);
        categoryBox.setBounds(300, 150, 400, 30);
        add(categoryBox);

        JLabel income = new JLabel("Income:");
        income.setBounds(100, 200, 150, 30);
        add(income);

        String[] incomes = {"<1,50,000", "<2,50,000", "<5,00,000", "Above 5,00,000"};
        incomeBox = new JComboBox(incomes);
        incomeBox.setBounds(300, 200, 400, 30);
        add(incomeBox);

        JLabel education = new JLabel("Education:");
        education.setBounds(100, 250, 150, 30);
        add(education);

        String[] educationLevels = {"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate"};
        educationBox = new JComboBox(educationLevels);
        educationBox.setBounds(300, 250, 400, 30);
        add(educationBox);

        JLabel occupation = new JLabel("Occupation:");
        occupation.setBounds(100, 300, 150, 30);
        add(occupation);

        String[] occupations = {"Salaried", "Self-Employed", "Business", "Student", "Retired"};
        occupationBox = new JComboBox(occupations);
        occupationBox.setBounds(300, 300, 400, 30);
        add(occupationBox);

        JLabel pan = new JLabel("PAN Number:");
        pan.setBounds(100, 350, 150, 30);
        add(pan);

        panTextField = new JTextField();
        panTextField.setBounds(300, 350, 400, 30);
        add(panTextField);

        JLabel aadhar = new JLabel("Aadhar Number:");
        aadhar.setBounds(100, 400, 150, 30);
        add(aadhar);

        aadharTextField = new JTextField();
        aadharTextField.setBounds(300, 400, 400, 30);
        add(aadharTextField);

        JLabel senior = new JLabel("Senior Citizen:");
        senior.setBounds(100, 450, 150, 30);
        add(senior);

        seniorYes = new JRadioButton("Yes");
        seniorNo = new JRadioButton("No");
        seniorYes.setBounds(300, 450, 100, 30);
        seniorNo.setBounds(450, 450, 100, 30);
        add(seniorYes);
        add(seniorNo);

        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(seniorYes);
        seniorGroup.add(seniorNo);

        JLabel account = new JLabel("Existing Account:");
        account.setBounds(100, 500, 150, 30);
        add(account);

        accYes = new JRadioButton("Yes");
        accNo = new JRadioButton("No");
        accYes.setBounds(300, 500, 100, 30);
        accNo.setBounds(450, 500, 100, 30);
        add(accYes);
        add(accNo);

        ButtonGroup accGroup = new ButtonGroup();
        accGroup.add(accYes);
        accGroup.add(accNo);

        next = new JButton("Next");
        next.setBounds(620, 550, 80, 30);
        next.addActionListener(this);
        add(next);

        setSize(850, 650);
        setLocation(350, 50);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        String religion = (String) religionBox.getSelectedItem();
        String category = (String) categoryBox.getSelectedItem();
        String income = (String) incomeBox.getSelectedItem();
        String education = (String) educationBox.getSelectedItem();
        String occupation = (String) occupationBox.getSelectedItem();
        String pan = panTextField.getText();
        String aadhar = aadharTextField.getText();

        String senior = seniorYes.isSelected() ? "Yes" : "No";
        String account = accYes.isSelected() ? "Yes" : "No";

        try {
            Conn c = new Conn();
            String query = "insert into signuptwo(formno, religion, category, income, education, occupation, pan, aadhar, senior_citizen, existing_account) values('"
        + formno + "','"
        + religion + "','"
        + category + "','"
        + income + "','"
        + education + "','"
        + occupation + "','"
        + pan + "','"
        + aadhar + "','"
        + senior + "','"
        + account + "')";


            c.s.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Signup Page 2 Completed");
            setVisible(false);
            new SignupThree(formno).setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error saving SignupTwo data");
        }
    }
}