package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddRoom extends JFrame{
    JTextField one,three;
    JButton add, back;
    JComboBox two,four,five;
    AddRoom(){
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

        JLabel heading = new JLabel("ADD ROOMS");
        heading.setBounds(100,15,160,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,22));
        heading.setForeground(new Color(111, 89, 135).darker().darker());
        panel2.add(heading);

        ImageIcon img = new ImageIcon("src/icon/roomser.png");
        Image img2 = img.getImage().getScaledInstance(170,170,Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(img2));
        image.setBounds(85,100,170,170);
        panel.add(image);

        ImageIcon img3 = new ImageIcon("src/icon/login2.png");
        Image img4 = img3.getImage().getScaledInstance(70,70,Image.SCALE_SMOOTH);
        JLabel image1 = new JLabel(new ImageIcon(img4));
        image1.setBounds(5,340,70,70);
        panel.add(image1);
//
//
        JLabel roomno = new JLabel("Room No");
        roomno.setForeground(new Color (111, 89, 135));
        roomno.setBounds(38,75,150,30);
        roomno.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(roomno);

        one = new JTextField();
        one.setBackground(new Color(186, 164, 210).darker());
        one.setBounds(172,77,150,24);
        one.setForeground(Color.white);
        panel2.add(one);
//
        JLabel avail = new JLabel("Availability");
        avail.setForeground(new Color (111, 89, 135));
        avail.setBounds(38,115,150,30);
        avail.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(avail);

        two = new JComboBox(new String[]{"Occupied","Available"});
        two.setBackground(new Color(186, 164, 210).darker());
        two.setBounds(172,118,150,23);
        two.setForeground(Color.white);
        panel2.add(two);

        JLabel price = new JLabel("Price");
        price.setForeground(new Color (111, 89, 135));
        price.setBounds(38,155,150,30);
        price.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(price);

        three = new JTextField();
        three.setBackground(new Color(186, 164, 210).darker());
        three.setBounds(172,157,150,24);
        three.setForeground(Color.white);
        panel2.add(three);

        JLabel clean = new JLabel("Cleaning Status");
        clean.setForeground(new Color (111, 89, 135));
        clean.setBounds(38,195,150,30);
        clean.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(clean);

        four = new JComboBox(new String[]{"Cleaned","Not Cleaned"});
        four.setBackground(new Color(186, 164, 210).darker());
        four.setBounds(172,198,150,23);
        four.setForeground(Color.white);
        panel2.add(four);

        JLabel bed = new JLabel("Bed Type");
        bed.setForeground(new Color (111, 89, 135));
        bed.setBounds(38,235,150,30);
        bed.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(bed);

        five = new JComboBox(new String[]{"Single Bed","Double Bed"});
        five.setBackground(new Color(186, 164, 210).darker());
        five.setBounds(172,240,150,23);
        five.setForeground(Color.white);
        panel2.add(five);

        add = new JButton("Add");
        add.setBackground(new Color(186, 164, 210).darker().darker());
        add.setForeground(Color.white);
        add.setFont(new Font("Tahoma",Font.PLAIN,14));
        add.setBounds(85,300,80,23);
        panel2.add(add);
        add.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                try{
                    conn c = new conn();
                    int room = Integer.parseInt(one.getText());
                    String available = (String)two.getSelectedItem();
                    String bed = (String) five.getSelectedItem();
                    int p = Integer.parseInt(three.getText());
                    String cleaning = (String)four.getSelectedItem();

                    String q = String.format("insert into room values(%d,'%s','%s',%d,'%s')",room,available,cleaning,p,bed);
                    int a = c.statement.executeUpdate(q);
                    JOptionPane.showMessageDialog(null,"Room added successfully");
                    AddRoom.this.setVisible(false);
                    SwingUtilities.invokeLater(Admin::new);

                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        back = new JButton("Back");
        back.setBackground(new Color(186, 164, 210).darker().darker());
        back.setForeground(Color.white);
        back.setFont(new Font("Tahoma",Font.PLAIN,14));
        back.setBounds(175,300,80,23);
        panel2.add(back);
        back.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                //SwingUtilities.invokeLater(Admin::new);
                AddRoom.this.setVisible(false);
            }
        });


        this.setVisible(true);
    }

//    public static void main(String[] args){
//        SwingUtilities.invokeLater(AddRoom::new);
//    }
}
