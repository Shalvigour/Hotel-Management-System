package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class AddEmployee extends JFrame{
    JLabel name;
    AddEmployee(){
        this.setSize(700,410);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBackground(Color.white);
        this.setUndecorated(true);
        this.setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(5,5,335,400);
        panel.setBackground(new Color(231,209,255));
        this.add(panel);
        panel.setLayout(null);

        JPanel panel2 = new JPanel();
        panel2.setBounds(340,5,355,400);
        panel2.setBackground(new Color(211, 189, 235));
        this.add(panel2);
        panel2.setLayout(null);

        JLabel heading = new JLabel("ADD EMPLOYEE");
        heading.setBounds(90,15,180,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,22));
        heading.setForeground(new Color(111, 89, 135).darker().darker());
        panel2.add(heading);

        ImageIcon img = new ImageIcon(getClass().getResource("/icons/addemp.png"));
        Image img2 = img.getImage().getScaledInstance(170,170,Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(img2));
        image.setBounds(85,85,170,170);
        panel.add(image);

        ImageIcon img3 = new ImageIcon(getClass().getResource("/icons/login2.png"));
        Image img4 = img3.getImage().getScaledInstance(70,70,Image.SCALE_SMOOTH);
        JLabel image1 = new JLabel(new ImageIcon(img4));
        image1.setBounds(5,310,70,70);
        panel.add(image1);


        //1
        name = new JLabel("Name");
        name.setForeground(new Color (111, 89, 135));
        name.setBounds(38,60,150,30);
        name.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(name);

        JTextField one = new JTextField();
        one.setBackground(new Color(186, 164, 210).darker());
        one.setBounds(172,63,150,24);
        one.setForeground(Color.white);
        panel2.add(one);


        //2
        JLabel age = new JLabel("Age");
        age.setForeground(new Color (111, 89, 135));
        age.setBounds(38,90,150,30);
        age.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(age);

        JTextField two = new JTextField();
        two.setBackground(new Color(186, 164, 210).darker());
        two.setBounds(172,95,150,24);
        two.setForeground(Color.white);
        panel2.add(two);

        //3
        JLabel gender = new JLabel("Gender");
        gender.setForeground(new Color (111, 89, 135));
        gender.setBounds(38,120,150,30);
        gender.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(gender);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(172,125,75,25);
        male.setBackground(new Color(211, 189, 235));

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(245,125,80,25);
        female.setBackground(new Color(211, 189, 235));

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);
        panel2.add(male);
        panel2.add(female);

        //4
        JLabel job_role = new JLabel("Job Role");
        job_role.setForeground(new Color (111, 89, 135));
        job_role.setBounds(38,150,150,30);
        job_role.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(job_role);

        JComboBox four = new JComboBox(new String[]{"Front Desk","House Keeping","Kitchen Staff","Room Service","Manager","Accountant","Chef"});
        four.setBackground(new Color(186, 164, 210).darker());
        four.setBounds(172,153,150,23);
        four.setForeground(Color.white);
        panel2.add(four);

        //5
        JLabel salary = new JLabel("Salary");
        salary.setForeground(new Color (111, 89, 135));
        salary.setBounds(38,180,150,30);
        salary.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(salary);

        JTextField five = new JTextField();
        five.setBackground(new Color(186, 164, 210).darker());
        five.setBounds(172,183,150,24);
        five.setForeground(Color.white);
        panel2.add(five);

        //6
        JLabel phone = new JLabel("Phone no.");
        phone.setForeground(new Color (111, 89, 135));
        phone.setBounds(38,210,150,30);
        phone.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(phone);

        JTextField six = new JTextField();
        six.setBackground(new Color(186, 164, 210).darker());
        six.setBounds(172,213,150,24);
        six.setForeground(Color.white);
        panel2.add(six);

        //7
        JLabel aadhar = new JLabel("Aadhar no.");
        aadhar.setForeground(new Color (111, 89, 135));
        aadhar.setBounds(38,240,150,30);
        aadhar.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(aadhar);

        JTextField seven = new JTextField();
        seven.setBackground(new Color(186, 164, 210).darker());
        seven.setBounds(172,243,150,24);
        seven.setForeground(Color.white);
        panel2.add(seven);

        //8
        JLabel email = new JLabel("Email ID");
        email.setForeground(new Color (111, 89, 135));
        email.setBounds(38,270,150,30);
        email.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(email);

        JTextField eight = new JTextField();
        eight.setBackground(new Color(186, 164, 210).darker());
        eight.setBounds(172,273,150,24);
        eight.setForeground(Color.white);
        panel2.add(eight);

        //9
        JButton add = new JButton("Add");
        add.setBackground(new Color(186, 164, 210).darker().darker());
        add.setForeground(Color.white);
        add.setFont(new Font("Tahoma",Font.PLAIN,14));
        add.setBounds(90,320,80,23);
        panel2.add(add);
        add.addActionListener(new ActionListener(){
            public void  actionPerformed(ActionEvent e){
                try{
                    conn c = new conn();
                    String n = one.getText();
                    int a = Integer.parseInt(two.getText());
                    String g = male.isSelected()?"male":"female";
                    String j = (String)four.getSelectedItem();
                    int s = Integer.parseInt(five.getText());
                    String p =six.getText();
                    String aa=seven.getText();
                    String x=eight.getText();

                    String q = String.format("insert into employee values('%s',%d,'%s','%s',%d,'%s','%s','%s')",n,a,g,j,s,p,aa,x);
                    c.statement.executeUpdate(q);

                    JOptionPane.showMessageDialog(null, "Employee details added successfully");
                    AddEmployee.this.setVisible(false);

                }catch(Exception E){
                    E.printStackTrace();
                }

            }
        });

        JButton back = new JButton("Back");
        back.setBackground(new Color(186, 164, 210).darker().darker());
        back.setForeground(Color.white);
        back.setFont(new Font("Tahoma",Font.PLAIN,14));
        back.setBounds(178,320,80,23);
        panel2.add(back);
        back.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                //SwingUtilities.invokeLater(Admin::new);
                AddEmployee.this.setVisible(false);
            }
        });


        this.setVisible(true);
    }
    public static void main(String[] args){
        SwingUtilities.invokeLater(AddEmployee::new);
    }
}
