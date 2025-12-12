    package Hotel.Management.System;

import Hotel.Management.System.*;

    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.*;

    public class Admin extends JFrame implements ActionListener{

        JButton addemp,addrooms,logout,back;
        JLabel  emplabel,roomslabel,hotellabel;
        JPanel  image,buttons,logo;
        Admin(){
            this.setSize(800,500);
            this.setLocationRelativeTo(null);
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            image = new JPanel();
            image.setBackground(new Color(231,209,255));
            this.add(image,BorderLayout.WEST);

            buttons = new JPanel();
            buttons.setBackground(new Color(231,209,255));
            this.add(buttons,BorderLayout.CENTER);

            logo = new JPanel();
            logo.setBackground(new Color(231,209,255));
            this.add(logo,BorderLayout.EAST);

            this.addComponentListener(new ComponentAdapter(){
                public void componentResized(ComponentEvent e){
                    image.setPreferredSize(new Dimension(getWidth()/4, getHeight()));
                    buttons.setPreferredSize(new Dimension(getWidth()/4, getHeight()));
                    logo.setPreferredSize(new Dimension(getWidth()/2, getHeight()));
                    getContentPane().revalidate();
                    getContentPane().repaint();

                }
            });

            SwingUtilities.invokeLater(new Runnable(){
               public void run(){
                   image.setLayout(new BoxLayout(image,BoxLayout.Y_AXIS));

                   image.add(Box.createVerticalGlue());
                   ImageIcon i1 = new ImageIcon("src/icon/employees.png");
                   Image ii1 = i1.getImage().getScaledInstance(Admin.this.getContentPane().getWidth()/6,Admin.this.getContentPane().getWidth()/6,Image.SCALE_SMOOTH);
                   emplabel = new JLabel(new ImageIcon(ii1));
                   emplabel.setMaximumSize(new Dimension(Integer.MAX_VALUE,Admin.this.getContentPane().getWidth()/5));
                   image.add(emplabel);

                   image.add(Box.createVerticalStrut(30));

                   ImageIcon i2 = new ImageIcon("src/icon/room.png");
                   Image ii2 = i2.getImage().getScaledInstance(Admin.this.getContentPane().getWidth()/6,Admin.this.getContentPane().getWidth()/6,Image.SCALE_SMOOTH);
                   roomslabel = new JLabel(new ImageIcon(ii2));
                   roomslabel.setMaximumSize(new Dimension(Integer.MAX_VALUE,Admin.this.getContentPane().getWidth()/5));
                   image.add(roomslabel);

                   image.add(Box.createVerticalGlue());

                   //buttons
                   buttons.setLayout(new BoxLayout(buttons,BoxLayout.Y_AXIS));

                   buttons.add(Box.createVerticalGlue());
                   Dimension buttonSize = new Dimension(170, 30);

                   addemp = new JButton("Add Employee");
                   addemp.setPreferredSize(buttonSize);
                   addemp.setMaximumSize(buttonSize);
                   addemp.setMinimumSize(buttonSize);
                   addemp.setBackground(new Color (111, 89, 135));
                   addemp.setForeground(Color.white);
                   addemp.setFont(new Font("Tahoma",Font.BOLD,16));
                   addemp.addActionListener(Admin.this);
                   buttons.add(addemp);

                   buttons.add(Box.createVerticalStrut(120));


                   addrooms = new JButton("Add Rooms");
                   addrooms.setPreferredSize(buttonSize);
                   addrooms.setMinimumSize(buttonSize);
                   addrooms.setMaximumSize(buttonSize);
                   addrooms.setBackground(new Color (111, 89, 135));
                   addrooms.setFont(new Font("Tahoma",Font.BOLD,16));
                   addrooms.setForeground(Color.white);
                   addrooms.addActionListener(Admin.this);
                   buttons.add(addrooms);

                   buttons.add(Box.createVerticalGlue());


                   logo.setLayout(new BorderLayout());

                   ImageIcon i=new ImageIcon("src/icon/login2.png");
                   Image ii=i.getImage().getScaledInstance(Admin.this.getContentPane().getWidth()/5,Admin.this.getContentPane().getWidth()/5,Image.SCALE_SMOOTH);
                   hotellabel = new JLabel(new ImageIcon(ii));
                   logo.add(hotellabel,BorderLayout.CENTER);

                   JPanel bottomPanel = new JPanel();
                   bottomPanel.setBackground(new Color(231,209,255));
                   bottomPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 4, 0));

                   logout = new JButton("Logout");
                   styleButton(logout);
                   logout.addActionListener(Admin.this);
                   bottomPanel.add(logout);

                   back = new JButton("Back");
                   styleButton(back);
                   back.addActionListener(Admin.this);
                   bottomPanel.add(back);

                   logo.add(bottomPanel, BorderLayout.SOUTH);


                   Admin.this.getContentPane().revalidate();
                   Admin.this.getContentPane().repaint();
               }
            });


            this.setVisible(true);
        }
        private void styleButton(JButton btn) {
            btn.setPreferredSize(new Dimension(90, 23));
            btn.setBackground(new Color(111, 89, 135).darker().darker());
            btn.setForeground(Color.white);
            btn.setFont(new Font("Tahoma", Font.PLAIN, 14));
        }

        public void actionPerformed(ActionEvent e){
            if(e.getSource()==addemp){
                SwingUtilities.invokeLater(AddEmployee::new);
            }else if(e.getSource()==addrooms){
                SwingUtilities.invokeLater(AddRoom::new);
            }else if(e.getSource()==logout){
                System.exit(102);
            }else{
                new Dashboard();
            }
        }


        public static void main(String[] args){
            SwingUtilities.invokeLater(Admin::new);
        }
    }
