package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;    //ActionListener, ActionEvent
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    JTextField textField1;
    JPasswordField passwordField1;
    JButton login, cancel;

    Login(){
        this.setLayout(new GridBagLayout());
        this.setSize(800,500);
        this.setLocationRelativeTo(null);
        //this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("HOTEL MANAGEMENT SYSTEM");
        GridBagConstraints gbc = new GridBagConstraints();

        getContentPane().setBackground(new Color(231,209,255));//3,45,48


        JLabel label1 = new JLabel("Username");
        JLabel label2 = new JLabel("Password");
        //label1.setBounds(40,60,100,30);
        //label2.setBounds(40,100,100,30);
        label1.setFont(new Font("Tahoma",Font.BOLD,16));
        label2.setFont(new Font("Tahoma",Font.BOLD,16));
        label1.setForeground(new Color (111, 89, 135));
        label2.setForeground(new Color (111, 89, 135));
        label1.setPreferredSize(new Dimension(100,30));
        label2.setPreferredSize(new Dimension(100,30));
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.ipadx=15;
        gbc.ipady=5;
        gbc.insets =new Insets(55,0,0,0);
        this.add(label1,gbc);
        gbc.gridx=0;
        gbc.gridy=1;
        gbc.insets =new Insets(0,0,0,0);
        this.add(label2,gbc);

        gbc.ipadx=0;
        gbc.ipady=0;
        textField1 = new JTextField();
        textField1.setPreferredSize(new Dimension(150,23));
        textField1.setForeground(Color.WHITE);
        textField1.setBackground(new Color(186, 164, 210));//26,104,110
        textField1.setFont(new Font("Tahoma",Font.PLAIN,15));
        gbc.gridx=1;
        gbc.gridy=0;
        gbc.insets =new Insets(55,0,0,0);
        this.add(textField1,gbc);

        passwordField1 = new JPasswordField();
        passwordField1.setPreferredSize(new Dimension(150,23));
        passwordField1.setForeground(Color.WHITE);
        passwordField1.setBackground(new Color(186, 164, 210));
        passwordField1.setFont(new Font("Tahoma",Font.PLAIN,15));
        gbc.gridx=1;
        gbc.gridy=1;
        gbc.insets =new Insets(0,0,0,0);
        this.add(passwordField1,gbc);

        ImageIcon img = new ImageIcon("src/icon/login2.png");
        Image image = img.getImage().getScaledInstance(200,200,Image.SCALE_SMOOTH);//255 AND 300
        ImageIcon finalImage = new ImageIcon(image);
        JLabel label = new JLabel(finalImage);
       // label.setBounds(318,-30,255,300);
        gbc.gridx=2;
        gbc.gridy=0;
        gbc.gridwidth=4;
        gbc.gridheight=4;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets =new Insets(0,15,50,0);
        this.add(label,gbc);

        gbc.gridwidth=1;
        gbc.gridheight=1;
        login = new JButton("Login");
        cancel = new JButton("Cancel");
        login.setPreferredSize(new Dimension(90,23));
        login.setBackground(new Color (111, 89, 135));
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Serif",Font.BOLD,14));
        gbc.gridx=0;
        gbc.gridy=2;
        gbc.insets =new Insets(20,0,0,0);
        gbc.anchor = GridBagConstraints.SOUTHEAST;
        login.addActionListener(this);
        this.add(login,gbc);

        cancel.setPreferredSize(new Dimension(90,23));
        cancel.setBackground(new Color (111, 89, 135));
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Serif",Font.BOLD,14));
        gbc.gridx=1;
        gbc.gridy=2;
        gbc.insets =new Insets(20,3,0,0);
        gbc.anchor = GridBagConstraints.SOUTHWEST;
        cancel.addActionListener(this);
        this.add(cancel,gbc);


        this.setVisible(true);

    }
    public void actionPerformed(ActionEvent e){
            if(e.getSource()==login){
                try{
                    conn c = new conn();
                    String user = textField1.getText();
                    String pass = passwordField1.getText();

                    String q = "select * from login where username = '"+user+"' and password = '"+pass+"'";
                    ResultSet resultSet = c.statement.executeQuery(q);
                    if(resultSet.next()){
                        new Dashboard();
                    }else{
                        JOptionPane.showMessageDialog(null,"Invalid Credentials");
                    }
                }catch(Exception E){
                    E.printStackTrace();
                }
            }else{
                System.exit(102);
            }
    }

    //public static void main(String[] args){
    //    new Login();
    //}
}
