package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame{

    Splash(){
        this.setSize(700, 500);//858,680
        this.setLocation(250,50);
        this.setLocationRelativeTo(null);
        //this.setVisible(true);
        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("HOTEL MANAGEMENT SYSTEM");

        ImageIcon imageIcon = new ImageIcon("src/icon/splash.gif");
        Image img = imageIcon.getImage().getScaledInstance(700,500,Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(img));
        label.setBounds(0,0,700,500);
        this.add(label);


        this.setVisible(true);
        //this.repaint();

        try{
            Thread.sleep(5000);
            new Login();
            setVisible(false);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        new Splash();
    }
}
