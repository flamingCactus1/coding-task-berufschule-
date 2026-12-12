package view;

import javax.swing.*;

public class MainFrame extends JFrame {

    public MainFrame(GamePanel gamePanel) {

        setTitle("Tamagotchi");

        setSize(480, 640);

        setResizable(false);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setContentPane(gamePanel);
    }
}