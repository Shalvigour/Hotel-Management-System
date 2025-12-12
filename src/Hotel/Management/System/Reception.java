package Hotel.Management.System;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Reception extends JFrame{
    Reception(){
        this.setSize(800,500);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.white);

        JPanel west = new JPanel();
        JPanel center = new JPanel();
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, west, center);
        split.setDividerLocation(0.2);
        this.addComponentListener(new ComponentAdapter(){
            public void componentResized(ComponentEvent e){
                split.setDividerLocation(0.2);
            }
        });
        this.add(split);
        west.setBackground(new Color(231,209,255));
        center.setBackground(new Color(231,209,255));

        west.setLayout(new BoxLayout(west,BoxLayout.Y_AXIS));

        //buttons
        JButton b1 = new JButton("New Customer Form");
        JButton b2 = new JButton("Rooms");
        JButton b3 = new JButton("Employee Info");
        JButton b4 = new JButton("Customer Info");
        JButton b5 = new JButton("Check Out");
        //JButton b6 = new JButton("Update Check-in Details");
        JButton b7 = new JButton("Back");
        JButton b8 = new JButton("Logout");

        ImageIcon img = new ImageIcon("src/icon/login2.png");
        Image img1 = img.getImage().getScaledInstance(150,150,Image.SCALE_SMOOTH);
        JLabel label = new JLabel(new ImageIcon(img1));
        //label.setPreferredSize(new Dimension(150,150));

        b1.setMaximumSize(new Dimension(Integer.MAX_VALUE,35));
        b1.setBackground(new Color(186, 164, 210));
        b1.setForeground(Color.white);
        west.add(b1);
        b1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent E){
                try{
                    if(E.getSource()==b1){
                        SwingUtilities.invokeLater(NewCustomer::new);
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        west.add(Box.createVerticalStrut(5));
        b2.setMaximumSize(new Dimension(Integer.MAX_VALUE,35));
        b2.setBackground(new Color(186, 164, 210));
        b2.setForeground(Color.white);
        west.add(b2);
        b2.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent E){
                try{
                    if(E.getSource()==b2){
                        SwingUtilities.invokeLater(Room::new);
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        west.add(Box.createVerticalStrut(5));
        b3.setMaximumSize(new Dimension(Integer.MAX_VALUE,35));
        b3.setBackground(new Color(186, 164, 210));
        b3.setForeground(Color.white);
        west.add(b3);
        b3.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent E){
                try{
                    if(E.getSource()==b3){
                        SwingUtilities.invokeLater(Employee::new);
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        west.add(Box.createVerticalStrut(5));
        b4.setMaximumSize(new Dimension(Integer.MAX_VALUE,35));
        b4.setBackground(new Color(186, 164, 210));
        b4.setForeground(Color.white);
        west.add(b4);
        b4.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent E){
                try{
                    if(E.getSource()==b4){
                        SwingUtilities.invokeLater(Customer::new);
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        west.add(Box.createVerticalStrut(5));
        b5.setMaximumSize(new Dimension(Integer.MAX_VALUE,35));
        b5.setBackground(new Color(186, 164, 210));
        b5.setForeground(Color.white);
        west.add(b5);
        b5.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent E){
                try{
                    if(E.getSource()==b5){
                        SwingUtilities.invokeLater(CheckOut::new);
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
//        west.add(Box.createVerticalStrut(5));
//        b6.setMaximumSize(new Dimension(Integer.MAX_VALUE,35));
//        b6.setBackground(new Color(186, 164, 210));
//        b6.setForeground(Color.white);
//        west.add(b6);
//        b6.addActionListener(new ActionListener(){
//            public void actionPerformed(ActionEvent E){
//                try{
//                    if(E.getSource()==b6){
//
//                    }
//                }catch(Exception e){
//                    e.printStackTrace();
//                }
//            }
//        });



        west.add(Box.createVerticalGlue());
        label.setMaximumSize(new Dimension(Integer.MAX_VALUE,150));
        west.add(label);
        b7.setMaximumSize(new Dimension(Integer.MAX_VALUE,35));
        b7.setBackground(new Color (111, 89, 135));
        b7.setForeground(Color.white);
        west.add(b7);
        b7.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent E){
                try{
                    if(E.getSource()==b7){
                        new Dashboard();

                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        west.add(Box.createVerticalStrut(5));
        b8.setMaximumSize(new Dimension(Integer.MAX_VALUE,35));
        b8.setBackground(new Color (111, 89, 135));
        b8.setForeground(Color.white);
        west.add(b8);
        b8.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent E){
                try{
                    if(E.getSource()==b8){
                        System.exit(102);
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });

        this.setVisible(true);
    }

    public static void main(String[] args){
        new Reception();
    }
}
