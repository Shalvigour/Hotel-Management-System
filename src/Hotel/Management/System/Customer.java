package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Customer extends JFrame{
    JTable table;
    JButton back;

    Customer(){
        this.setSize(730,410);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setUndecorated(true);
        this.setLayout(null);
        getContentPane().setBackground(Color.white);

        JPanel panel = new JPanel();
        panel.setBounds(5,5,720,400);
        panel.setLayout(null);
        panel.setBackground(new Color(231,209,255));
        this.add(panel);

        JLabel heading = new JLabel("Customer Details");
        heading.setForeground(new Color(111, 89, 135).darker().darker());
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        heading.setBounds(250,10,200,30);
        panel.add(heading);

        table = new JTable();
        table.setBounds(5,80,710,260);
        table.setBackground(new Color(231,209,255));
        try{
            conn c = new conn();
            String q = "select * from customer order by Room_Number asc";
            ResultSet resultset = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultset));

        }catch(Exception E){
            E.printStackTrace();
        }
        //panel.add(table);

        back = new JButton("Back");
        back.setBounds(320,325,70,20);
        back.setForeground(Color.white);
        back.setBackground(new Color(186, 164, 210).darker().darker());
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Customer.this.setVisible(false);
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(5, 60, 710, 260);
        scrollPane.getViewport().setBackground(new Color(231, 209, 255));
        panel.add(scrollPane);
        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(231,209,255).darker());
        header.setForeground(Color.white);

        this.setVisible(true);
    }

    //public static void main(String[] args){
//        SwingUtilities.invokeLater(Customer::new);
//    }
}
