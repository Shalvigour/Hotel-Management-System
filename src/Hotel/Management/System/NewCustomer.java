package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class NewCustomer extends JFrame {

    JLabel id,number,name,gender,roomno,time,deposit;
    JButton back,add;
    NewCustomer(){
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

        JLabel heading = new JLabel("NEW CUSTOMER FORM");
        heading.setBounds(55,15,260,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        heading.setForeground(new Color(111, 89, 135).darker().darker());
        panel2.add(heading);

        ImageIcon img = new ImageIcon("src/icon/customer.png");
        Image img2 = img.getImage().getScaledInstance(170,170,Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(img2));
        image.setBounds(85,100,170,170);
        panel.add(image);

        ImageIcon img3 = new ImageIcon("src/icon/login2.png");
        Image img4 = img3.getImage().getScaledInstance(70,70,Image.SCALE_SMOOTH);
        JLabel image1 = new JLabel(new ImageIcon(img4));
        image1.setBounds(5,340,70,70);
        panel.add(image1);

        //1
        id = new JLabel("ID:");
        id.setForeground(new Color (111, 89, 135));
        id.setBounds(38,70,150,30);
        id.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(id);

        JComboBox one = new JComboBox(new String[]{"Passport","Aadhar card","Voter ID","Driving Licence"} );
        one.setBounds(155,72,150,24);
        one.setBackground(new Color(186, 164, 210).darker());
        one.setForeground(Color.white);
        panel2.add(one);

        //2
        number = new JLabel("ID Number:");
        number.setForeground(new Color (111, 89, 135));
        number.setBounds(38,105,150,30);
        number.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(number);

        JTextField two = new JTextField();
        two.setBounds(155,107,150,24);
        two.setBackground(new Color(186, 164, 210).darker());
        two.setForeground(Color.white);
        panel2.add(two);

        //3
        name = new JLabel("Name:");
        name.setForeground(new Color (111, 89, 135));
        name.setBounds(38,140,150,30);
        name.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(name);

        JTextField three = new JTextField();
        three.setBounds(155,142,150,24);
        three.setBackground(new Color(186, 164, 210).darker());
        three.setForeground(Color.white);
        panel2.add(three);

        //4
        gender = new JLabel("Gender:");
        gender.setForeground(new Color (111, 89, 135));
        gender.setBounds(38,175,150,30);
        gender.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(gender);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(155,177,60,24);
        male.setBackground(new Color(211, 189, 235));
        panel2.add(male);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(230,177,70,25);
        female.setBackground(new Color(211, 189, 235));
        panel2.add(female);

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        //5
        roomno = new JLabel("Room no. :");
        roomno.setForeground(new Color (111, 89, 135));
        roomno.setBounds(38,210,150,30);
        roomno.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(roomno);

        JComboBox five = new JComboBox(new Integer[]{});
        try{
            conn c = new conn();
            ResultSet resultset = c.statement.executeQuery("select * from room");
            while(resultset.next()){
                int v=resultset.getInt("roomnumber");
                String w = resultset.getString("availability");
                if(w.equals("Available")){
                    five.addItem(v);
                }
            }
        }catch(Exception E){
            E.printStackTrace();
        }
        five.setBounds(155,212,150,24);
        five.setBackground(new Color(186, 164, 210).darker());
        five.setForeground(Color.white);
        panel2.add(five);

        //6
        time = new JLabel("Checked - in:");
        time.setForeground(new Color (111, 89, 135));
        time.setBounds(38,245,150,30);
        time.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(time);

        JLabel six = new JLabel(""+new Date());
        six.setBounds(155,248,160,24);
        six.setFont(new Font("Tahoma",Font.PLAIN,12));
        panel2.add(six);

        //7
        deposit = new JLabel("Deposit:");
        deposit.setForeground(new Color (111, 89, 135));
        deposit.setBounds(38,280,150,30);
        deposit.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(deposit);

        JTextField seven = new JTextField();
        seven.setBounds(155,282,150,24);
        seven.setBackground(new Color(186, 164, 210).darker());
        seven.setForeground(Color.white);
        panel2.add(seven);

        //8
        add = new JButton("Add");
        add.setBounds(120,330,70,20);
        add.setBackground(new Color(186, 164, 210).darker().darker());
        add.setForeground(Color.white);
        add.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel2.add(add);
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    conn c = new conn();
                    String a = (String)one.getSelectedItem();
                    String b = two.getText();
                    String cc = three.getText();
                    String d = male.isSelected()?"Male":"Female";
                    int ee = Integer.parseInt(five.getSelectedItem().toString());
                    String f = six.getText();
                    int g = Integer.parseInt(seven.getText());

                    String q = String.format("insert into customer values('%s','%s','%s','%s',%d,'%s',%d)",a,b,cc,d,ee,f,g);
                    c.statement.executeUpdate(q);
                    String qq = "Update room set availability = 'Occupied' where roomnumber ="+ee;
                    c.statement.executeUpdate(qq);
                    JOptionPane.showMessageDialog(null,"Customer Added Successfully");
                    NewCustomer.this.setVisible(false);

                }catch(Exception E){
                    E.printStackTrace();
                }

            }
        });

        back = new JButton("Back");
        back.setBounds(195,330,70,20);
        back.setBackground(new Color(186, 164, 210).darker().darker());
        back.setForeground(Color.white);
        back.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel2.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NewCustomer.this.setVisible(false);
            }
        });


        this.setVisible(true);
    }

//    public static void main(String[] args){
//        SwingUtilities.invokeLater(NewCustomer::new);
//    }
}
