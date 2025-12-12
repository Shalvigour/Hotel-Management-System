package Hotel.Management.System;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener{
    JButton rec = new JButton("Receptionist");
    JButton admin = new JButton("Admin");

    Dashboard(){
        //this.setLayout(new GridBagLayout());
        this.setSize(800,500);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("HOTEL MANAGEMENT SYSTEM");
        JPanel panel = new JPanel() {
            ImageIcon img = new ImageIcon("src/icon/Dashboard.gif");
            @Override
            protected void paintComponent (Graphics g){
                super.paintComponent(g);
                // Draw scaled GIF
                g.drawImage(img.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        this.add(panel);
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        ImageIcon recimg = new ImageIcon("src/icon/Reception.png");
        Image i1 = recimg.getImage().getScaledInstance(180,175,Image.SCALE_SMOOTH);
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.gridwidth =2;
        gbc.gridheight =3;
        gbc.insets = new Insets(0,0,0,140);
        gbc.anchor = GridBagConstraints.NORTHEAST;
        panel.add(new JLabel(new ImageIcon(i1)),gbc);

        ImageIcon adminimg = new ImageIcon("src/icon/boss.png");
        Image i2 = adminimg.getImage().getScaledInstance(180,165,Image.SCALE_SMOOTH);
        gbc.gridx=3;
        gbc.gridy=0;
        gbc.gridwidth =2;
        gbc.gridheight =3;
        gbc.insets = new Insets(0,140,0,0);
        gbc.anchor = GridBagConstraints.NORTHEAST;
        panel.add(new JLabel(new ImageIcon(i2)),gbc);

        gbc.gridwidth =1;
        gbc.gridheight =1;
        //gbc.insets = new Insets(0,0,0,0);
        //gbc.anchor = GridBagConstraints.CENTER;


        rec.setFont(new Font("Tahoma",Font.BOLD,15));
        rec.setBackground(new Color(255,98,0));
        rec.setForeground(Color.white);
        rec.setPreferredSize(new Dimension(135,26));
        gbc.gridx=0;
        gbc.gridy=3;
        gbc.insets = new Insets(0,20,0,0);
        gbc.anchor = GridBagConstraints.NORTH;
        rec.addActionListener(this);
        panel.add(rec,gbc);


        admin.setFont(new Font("Tahoma",Font.BOLD,15));
        admin.setBackground(new Color(255,98,0));
        admin.setForeground(Color.white);
        admin.setPreferredSize(new Dimension(130,27));
        gbc.gridx=3;
        gbc.gridy=3;
        gbc.insets = new Insets(-5,180,0,30);
        gbc.anchor = GridBagConstraints.NORTHEAST;
        admin.addActionListener(this);
        panel.add(admin,gbc);

        this.setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == rec){
            new Reception();
        }else{
            SwingUtilities.invokeLater(Admin::new);
        }
    }

    //public static void main(String[] args){
        //new Dashboard();
    //}
}
