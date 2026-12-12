package view;

import model.Pet;
import model.Need;
import ui.BarPanel;
import ui.ButtonPanel;
import ui.ItemOverlay;
import utils.SpriteLoader;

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

    // NEU: Views für den GameController
    private final PetView petView;
    private final ButtonPanel buttonPanel;
    private final ItemOverlay itemOverlay;
    private final BarPanel[] bars;

    public GamePanel(Pet pet) {

        setLayout(new BorderLayout());

        background = SpriteLoader.get("tamagotchi_background_crop");

        // Oberer Bereich
        topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        barContainer = new JPanel(new BorderLayout());
        barContainer.setOpaque(false);

        animalButton = new JButton("Tier");

        topPanel.add(barContainer, BorderLayout.CENTER);
        topPanel.add(animalButton, BorderLayout.EAST);

        // NEU: Statusbalken erstellen
        JPanel barsPanel = new JPanel(
                new GridLayout(1, Need.values().length, 5, 5)
        );
        barsPanel.setOpaque(false);

        bars = new BarPanel[Need.values().length];

        for (int i = 0; i < Need.values().length; i++) {
            bars[i] = new BarPanel(Need.values()[i]);
            barsPanel.add(bars[i]);
        }

        barContainer.add(barsPanel, BorderLayout.CENTER);

        // Mittlerer Bereich
        petPanel = new JPanel(new BorderLayout());
        petPanel.setOpaque(false);

        // NEU: PetView und Feedback-Overlay
        petView = new PetView(pet);
        itemOverlay = new ItemOverlay();

        JPanel overlayPanel = new JPanel();
        overlayPanel.setOpaque(false);
        overlayPanel.setLayout(new OverlayLayout(overlayPanel));

        petView.setAlignmentX(0.5f);
        petView.setAlignmentY(0.5f);

        itemOverlay.setAlignmentX(0.5f);
        itemOverlay.setAlignmentY(0.5f);

        overlayPanel.add(itemOverlay);
        overlayPanel.add(petView);

        petPanel.add(overlayPanel, BorderLayout.CENTER);

        // Unterer Bereich
        actionPanel = new JPanel(new BorderLayout());
        actionPanel.setOpaque(false);

        // NEU: Aktionsbuttons
        buttonPanel = new ButtonPanel();
        buttonPanel.setOpaque(false);

        actionPanel.add(buttonPanel, BorderLayout.CENTER);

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

    public PetView getPetView() {
        return petView;
    }

    public ButtonPanel getButtonPanel() {
        return buttonPanel;
    }

    public ItemOverlay getItemOverlay() {
        return itemOverlay;
    }

    public BarPanel[] getBars() {
        return bars.clone();
    }
}