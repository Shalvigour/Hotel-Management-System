package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.*;

public class CheckOut extends JFrame implements ActionListener{

    JComboBox one;
    String a,b,d;
    JLabel two,three,four;
    JTextField six;
    JButton back,check,check_out;

    CheckOut(){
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

        JLabel heading = new JLabel("CHECK - OUT FORM");
        heading.setBounds(70,15,260,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        heading.setForeground(new Color(111, 89, 135).darker().darker());
        panel2.add(heading);

        ImageIcon img = new ImageIcon("src/icon/login2.png");
        Image img2 = img.getImage().getScaledInstance(170,170,Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(img2));
        image.setBounds(85,100,170,170);
        panel.add(image);

//        ImageIcon img3 = new ImageIcon("src/icon/login2.png");
//        Image img4 = img3.getImage().getScaledInstance(70,70,Image.SCALE_SMOOTH);
//        JLabel image1 = new JLabel(new ImageIcon(img4));
//        image1.setBounds(5,340,70,70);
//        panel.add(image1);

        //1
        JLabel customerid = new JLabel("Customer ID: ");
        customerid.setBounds(38,75,150,30);
        customerid.setForeground(new Color (111, 89, 135));
        customerid.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(customerid);

        one = new JComboBox(new String[]{});
        one.setBackground(new Color(186, 164, 210).darker());
        one.setBounds(180,77,150,24);
        one.setForeground(Color.white);
        panel2.add(one);
        try{
            conn c = new conn();
            ResultSet resultset = c.statement.executeQuery("select * from customer");
            while(resultset.next()){
                one.addItem(resultset.getString("ID_Number"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }


        //2
        JLabel roomno = new JLabel("Room No. :");
        roomno.setForeground(new Color (111, 89, 135));
        roomno.setBounds(38,115,150,30);
        roomno.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(roomno);

        a ="";

        two = new JLabel(a);
        //two.setBackground(new Color(186, 164, 210).darker());
        two.setBounds(180,119,150,23);
        two.setForeground(new Color (111, 89, 135).darker());
        two.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(two);

        //3
        JLabel remaining = new JLabel("Remaining Bal. : ");
        remaining.setForeground(new Color (111, 89, 135));
        remaining.setBounds(38,155,160,30);
        remaining.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(remaining);
        b="";

        three = new JLabel(b);
        three.setBounds(180,159,150,24);
        three.setForeground(new Color (111, 89, 135).darker());
        three.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(three);

        //6
        JLabel paying = new JLabel("Paying: ");
        paying.setForeground(new Color (111, 89, 135));
        paying.setBounds(38,195,150,30);
        paying.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(paying);

        six = new JTextField();
        six.setBackground(new Color(186, 164, 210).darker());
        six.setBounds(180,199,150,24);
        six.setForeground(Color.white);
        panel2.add(six);

        //4
        JLabel checkedin = new JLabel("Checked - in:");
        checkedin.setForeground(new Color (111, 89, 135));
        checkedin.setBounds(38,235,150,30);
        checkedin.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(checkedin);

        d="";
        four = new JLabel(d);
        four.setForeground(new Color (111, 89, 135).darker());
        four.setBounds(180,238,150,24);
        four.setFont(new Font("Tahoma",Font.PLAIN,13));
        panel2.add(four);

        //5
        JLabel checkedout = new JLabel("Checked - out:");
        checkedout.setForeground(new Color (111, 89, 135));
        checkedout.setBounds(38,275,150,30);
        checkedout.setFont(new Font("Tahoma",Font.BOLD,15));
        panel2.add(checkedout);

        JLabel five = new JLabel(""+new Date());
        five.setBounds(180,278,165,24);
        five.setFont(new Font("Tahoma",Font.PLAIN,13));
        five.setForeground(new Color (111, 89, 135).darker());
        panel2.add(five);


        check_out = new JButton("Check out");
        check_out.setBackground(new Color(186, 164, 210).darker().darker());
        check_out.setForeground(Color.white);
        check_out.setFont(new Font("Tahoma",Font.PLAIN,14));
        check_out.setBounds(50,330,100,23);
        panel2.add(check_out);
        check_out.addActionListener(this);

        back = new JButton("Back");
        back.setBackground(new Color(186, 164, 210).darker().darker());
        back.setForeground(Color.white);
        back.setFont(new Font("Tahoma",Font.PLAIN,14));
        back.setBounds(155,330,80,23);
        panel2.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CheckOut.this.setVisible(false);
            }
        });

        check = new JButton("Check");
        check.setBackground(new Color(186, 164, 210).darker().darker());
        check .setForeground(Color.white);
        check .setFont(new Font("Tahoma",Font.PLAIN,14));
        check .setBounds(240,330,80,23);
        panel2.add(check );
        check.addActionListener(this);

        this.setVisible(true);

    }

    public void actionPerformed(ActionEvent e) {
        try{
            conn c = new conn();
            if(e.getSource()==check){
                String s = (String)one.getSelectedItem();
                ResultSet resultset = c.statement.executeQuery("select * from customer where ID_Number = "+s);
                resultset.next();
                a= String.valueOf(resultset.getInt("Room_Number"));
                two.setText(a);
                d = resultset.getString("Time");
                four.setText(d);
                int deposit = resultset.getInt("Deposit");
                ResultSet resultset1 = c.statement.executeQuery("select * from room where roomnumber = "+Integer.parseInt(a));
                resultset1.next();
                int price = resultset1.getInt("price");
                b=String.valueOf(price-deposit);
                three.setText(b);
            }
            else if(e.getSource()==check_out){
                int v = Integer.parseInt(two.getText());
                int vv = Integer.parseInt(three.getText());
                int vvv= Integer.parseInt(six.getText());
                if(vv==vvv){
                    String m = "delete from customer where Room_Number = "+v;
                    String mm = "Update room set availability = 'Available' where roomnumber ="+v;
                    c.statement.executeUpdate(m);
                    c.statement.executeUpdate(mm);

                    JOptionPane.showMessageDialog(null,"Checked out successfully");
                    this.setVisible(false);
                }else{
                    JOptionPane.showMessageDialog(null,"Pay Remaining Amount");
                }

            }
        }catch(Exception E) {
            E.printStackTrace();
        }
    }

    //public static void main(String[] args){
    //    SwingUtilities.invokeLater(CheckOut::new);
    //}
}
