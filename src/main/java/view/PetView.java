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

    private static String spriteFor(Pet pet) {
        String base = switch (pet.getType().name()) {
            case "HORSE" -> "pferd";
            case "CAT"   -> "katze";
            case "OWL"   -> "owl";
            default      -> "pferd";
        };
        return base.equals("owl") ? "owl" : base + "-1";
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        BufferedImage sprite = SpriteLoader.getScaled(spriteFor(pet), 200, 200);
        int x = (getWidth() - sprite.getWidth()) / 2;
        int y = (getHeight() - sprite.getHeight()) / 2;

        Graphics2D g2 = (Graphics2D) g.create();
        if (pet.isSleeping()) {
            g2.setComposite(AlphaComposite.SrcOver.derive(0.5f));  // dimmed = sleeping
        }
        g2.drawImage(sprite, x, y, this);
        g2.dispose();
    }



    @Override
    public void onPetChanged(Pet pet) {
        repaint();
    }
}