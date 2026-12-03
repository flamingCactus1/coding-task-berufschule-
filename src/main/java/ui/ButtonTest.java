package ui;

import javax.swing.JFrame;

public class ButtonTest {
    public static void main(String[] args) {
        JFrame frame = new JFrame("ButtonPanel Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ButtonPanel buttonPanel = new ButtonPanel();

        frame.setContentPane(buttonPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}