package ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;

public class OverlayTest {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Feedback ItemOverlay Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ItemOverlay overlay = new ItemOverlay();
        overlay.setBackground(Color.LIGHT_GRAY);

        JButton eatButton = new JButton("Essen");
        eatButton.addActionListener(e -> overlay.show("apfel"));

        JButton drinkButton = new JButton("Trinken");
        drinkButton.addActionListener(e -> overlay.show("wasser"));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(eatButton);
        buttonPanel.add(drinkButton);

        frame.getContentPane().add(overlay, BorderLayout.CENTER);
        frame.getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}