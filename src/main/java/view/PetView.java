package view;

import model.Pet;
import model.PetListener;
import utils.SpriteLoader;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Locale;

public class PetView extends JPanel implements PetListener {

    private final Pet pet;

    public PetView(Pet pet) {

        this.pet = pet;

        setOpaque(false);
    }

    private String feedbackSprite;
    private Timer feedbackTimer;

    public void showFeedback(String name) {

        feedbackSprite = name;
        repaint();

        if (feedbackTimer != null) {
            feedbackTimer.stop();
        }

        feedbackTimer = new Timer(1000, e -> {
            feedbackSprite = null;
            repaint();
        });

        feedbackTimer.setRepeats(false);
        feedbackTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        String type = pet.getType()
                .name().toLowerCase(Locale.ROOT);

        String state;

        if (pet.isSleeping()) {
            state = "_sleep";

        } else if (pet.needsMedicine()) {
            state = "_sick";

        } else {
            state = "_normal";
        }

        BufferedImage sprite = SpriteLoader.getScaled(
                type + state, 200, 200
        );

        int x = (getWidth() - sprite.getWidth()) / 2;
        int y = (getHeight() - sprite.getHeight()) / 2;

        g.drawImage(sprite, x, y, this);
    }



    @Override
    public void onPetChanged(Pet pet) {
        repaint();
    }
}