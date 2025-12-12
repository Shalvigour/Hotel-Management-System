package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;


public class Room extends JFrame implements ActionListener{

    JCheckBox box;
    JComboBox box1;
    JLabel roomtype,roomno,cleaned,avail,bedtype,price;
    JTable table;
    JButton search,back;

    Room(){

        this.setSize(700,410);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setUndecorated(true);
        this.setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(5,5,690,400);
        panel.setLayout(null);
        panel.setBackground(new Color(231,209,255));
        this.add(panel);

        JLabel heading = new JLabel("Search For Rooms");
        heading.setForeground(new Color(111, 89, 135).darker().darker());
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        heading.setBounds(250,10,200,30);
        panel.add(heading);

        box = new JCheckBox("Display only Available");
        box.setBounds(420,65,200,20);
        box.setForeground(new Color(186, 164, 210).darker().darker());
        box.setBackground(new Color(231,209,255));
        panel.add(box);

        roomtype = new JLabel("Select Room Type");
        roomtype.setBounds(50,65,150,20);
        roomtype.setForeground(new Color(186, 164, 210).darker().darker());
        panel.add(roomtype);

        box1 = new JComboBox(new String[]{"All","Single Bed","Double Bed"});
        box1.setBounds(165,65,100,20);
        box1.setBackground(new Color(186, 164, 210));
        panel.add(box1);

        roomno = new JLabel("Room no");
        roomno.setBounds(10,115,60,20);
        panel.add(roomno);

        avail = new JLabel("Availability");
        avail.setBounds(150,115,70,20);
        panel.add(avail);

        price = new JLabel("Price");
        price.setBounds(420,115,70,20);
        panel.add(price);

        cleaned = new JLabel("Cleaning status");
        cleaned.setBounds(280,115,100,20);
        panel.add(cleaned);

        bedtype = new JLabel("Bed Type");
        bedtype.setBounds(550,115,100,20);
        panel.add(bedtype);

        table = new JTable();
        table.setBackground(new Color(231,209,255));
        table.setBounds(10,140,670,165);
        panel.add(table);

        search = new JButton("Search");
        search.setBackground(new Color(186, 164, 210).darker().darker());
        search.setBounds(250,310,75,20);
        search.setForeground(Color.white);
        panel.add(search);
        search.addActionListener(this);

        back = new JButton("Back");
        back.setBounds(330,310,75,20);
        back.setBackground(new Color(186, 164, 210).darker().darker());
        back.setForeground(Color.white);
        panel.add(back);
        back.addActionListener(this);


        this.setVisible(true);

        try{
            conn c = new conn();
            String q = "Select * from room ORDER BY roomnumber ASC";
            ResultSet resultset = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultset));

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()==back){
            this.setVisible(false);
        }else{
            try{
                conn c = new conn();
                String ans = (String)box1.getSelectedItem();
                String fin;
                switch(ans){
                    case "All":
                        fin = "*";
                        break;
                    case "Single bed":
                        fin="Single bed";
                        break;
                    default:
                        fin="Double bed";
                        break;
                }
                String q;
                Boolean val = box.isSelected();
                if(fin=="*" && val){
                    q = "select * from room where availability = 'Available'";
                }else if(fin == "*"){
                    q = "select * from room";
                }else if(val){
                    q="select * from room where availability = 'Available' and bed_type = '"+box1.getSelectedItem()+"'";
                }else{
                    q="select * from room where bed_type = '"+box1.getSelectedItem()+"'";
                }
                ResultSet resultset = c.statement.executeQuery(q);
                table.setModel(DbUtils.resultSetToTableModel(resultset));

            }catch(Exception E){
                E.printStackTrace();
            }
        }
    }
    //public static void main(String[] args){
    //    SwingUtilities.invokeLater(Room::new);
    //}
}
