package main;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;
import javax.swing.*;
import view.GamePanel;

/**
 * Main class of the game
 */
public class Main {
    public static void main(String[] args) {

        JFrame frame1 = new JFrame();
        Size size = new Size(frame1);
        frame1.add(size);
        frame1.pack();
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setVisible(true);


        /*JFrame frame = new JFrame();
        GamePanel gamePanel = new GamePanel(3);

        try {
            BufferedImage image = ImageIO.read(Main.class.getResourceAsStream("/images/plumber.png"));
            frame.setIconImage(image);
            frame.setTitle("CRAZY PLUMBER ED3A");
        } catch (Exception e) {
            e.printStackTrace();
        }
        frame.setMinimumSize(new Dimension(320, 320));
        frame.setMaximumSize(new Dimension(960,960));
        frame.setPreferredSize(new Dimension(960,960));
        frame.setLocationRelativeTo(null);
        
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        frame.add(gamePanel);
        
        frame.pack();
        frame.setVisible(true);
        
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setLocation(dim.width/2 - frame.getWidth()/2, dim.height/2 - frame.getHeight()/2);
        
        gamePanel.startGameThread();
        frame.setSize(new Dimension(320,320));*/
    }
}