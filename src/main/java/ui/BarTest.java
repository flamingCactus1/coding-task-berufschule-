package ui;

import ui.BarPanel.Need;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.FlowLayout;

public class BarTest {

    private static int currentLevel = 1;

    public static void main(String[] args) {
        JFrame frame = new JFrame("BarPanel Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new FlowLayout());


        BarPanel hungerBar = new BarPanel(Need.HUNGER);
        BarPanel thirstinessBar = new BarPanel(Need.THIRSTINESS);
        BarPanel healthBar = new BarPanel(Need.HEALTH);
        BarPanel walkBar = new BarPanel(Need.WALK);

        // make start lvl 1
        hungerBar.setLevel(currentLevel);
        thirstinessBar.setLevel(currentLevel);
        healthBar.setLevel(currentLevel);
        walkBar.setLevel(currentLevel);

        JButton plusButton = new JButton("+");

        // button change lvl 1 -> 2 -> 3 -> 4 -> 1 ...
        plusButton.addActionListener(e -> {
            currentLevel++;
            if (currentLevel > 4) {
                currentLevel = 1;
            }

            System.out.println("start lvl: " + currentLevel);
            hungerBar.setLevel(currentLevel);
            thirstinessBar.setLevel(currentLevel);
            healthBar.setLevel(currentLevel);
            walkBar.setLevel(currentLevel);
        });

        panel.add(hungerBar);
        panel.add(thirstinessBar);
        panel.add(healthBar);
        panel.add(walkBar);
        panel.add(plusButton);

        frame.setContentPane(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}