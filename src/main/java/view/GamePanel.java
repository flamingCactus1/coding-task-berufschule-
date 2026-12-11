package view;

import util.SpriteLoader;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class GamePanel extends JPanel {

    private final JPanel topPanel;
    private final JPanel barContainer;
    private final JPanel petPanel;
    private final JPanel actionPanel;

    private final JButton animalButton;

    private final BufferedImage background;

    public GamePanel() {

        setLayout(new BorderLayout());

        background = SpriteLoader.get("background");

        // Oberer Bereich
        topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        barContainer = new JPanel(new BorderLayout());
        barContainer.setOpaque(false);

        animalButton = new JButton("Tier");

        topPanel.add(barContainer, BorderLayout.CENTER);
        topPanel.add(animalButton, BorderLayout.EAST);

        // Mittlerer Bereich
        petPanel = new JPanel(new BorderLayout());
        petPanel.setOpaque(false);

        // Unterer Bereich
        actionPanel = new JPanel(new BorderLayout());
        actionPanel.setOpaque(false);

        add(topPanel, BorderLayout.NORTH);
        add(petPanel, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.drawImage(
                background,
                0, 0,
                getWidth(), getHeight(),
                this
        );
    }

    public JPanel getBarContainer() {
        return barContainer;
    }

    public JPanel getPetPanel() {
        return petPanel;
    }

    public JPanel getActionPanel() {
        return actionPanel;
    }

    public JButton getAnimalButton() {
        return animalButton;
    }
}